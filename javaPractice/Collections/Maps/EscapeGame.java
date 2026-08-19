package edu.umass;
import java.util.*;

public class EscapeGame{

	public enum Compass{

		N,
		S,
		E,
		W;
		
		public String returnWord(){
		
			String[] directions = {"North","South","East","West"};
			return directions[this.ordinal()];
		}
	}

	public record Room(String description, Map<Compass,String> exits){

		
	}

	private String stationData = """
		cellblock,A cold holding cell. The door is ajar.,N:corridor
		corridor,A dim corridor with flickering lights.,S:cellblock,N:engineroom,E:airlock
		engineroom,Engines hum around you. Wires everywhere.,S:corridor,E:podbay
		airlock,Warning lights flash red here.,W:corridor
		podbay,You see the escape pod! You made it out!,W:engineroom""";

	private Map<String,Room> stationLayout;


	public EscapeGame(){

		stationLayout = new HashMap<>();

		loadLocations();
	}	

	public void loadLocations(){

		List<String> locations = new ArrayList<>(Arrays.asList(stationData.split("\\R",-1)));
		
		for(String s: locations){

			s = s.trim();
			String[] parts = s.split(",", 3);
			String key = parts[0];
			String description = parts[1];
			String exit_chunk = parts[2];
			stationLayout.put(key,new Room(description,loadDirection(exit_chunk)));
			
		}
	}


	public Map<Compass,String> loadDirection(String exit_chunk){

		List<String> locs = new ArrayList<>(Arrays.asList(exit_chunk.split(",")));
		Map<Compass,String> exits = new HashMap<>();
		for(String s:locs){

			String[] keyValue = s.split(":");
			exits.put(Compass.valueOf(keyValue[0]),keyValue[1]);
						
		}

		return exits;
	}


	public void play(){

		Scanner sc = new Scanner(System.in);
		String currentLocation = "cellblock";
		
		while(true){

			Room currentRoom = stationLayout.get(currentLocation);
			System.out.println(currentRoom.description());
			
			for(Compass direction : currentRoom.exits().keySet()) {
				
				System.out.print(direction.returnWord() + " ");
			}

			System.out.println();
			System.out.println("Enter a direction, or Q to quit: ");
			String input = sc.nextLine().trim();
			
			if(input.equalsIgnoreCase("q")){

				System.out.println("You quit the game");
				break;
			}

			Compass direction = null;
			
			for(Compass c : Compass.values()){

				if(c.name().equalsIgnoreCase(input) ||c.returnWord().equalsIgnoreCase(input)) {
						
					direction = c;
					break;	
				}
			}


			if(direction == null){

				System.out.println("Invalid direction.");
				continue;
			}

			if (!currentRoom.exits().containsKey(direction)) {
		        
				System.out.println("You can't go that way.");
				continue;	
        		}

			currentLocation = currentRoom.exits().get(direction);
		
			if (currentLocation.equals("podbay")) {
	
            			Room winningRoom = stationLayout.get(currentLocation);

            			System.out.println(winningRoom.description());
            			System.out.println("YOU ESCAPED! Congratulations.");
            			break;
       			}
		}
	}

	

}
