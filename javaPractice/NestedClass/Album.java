package edu.umass;
import java.util.*;

public class Album{
	
	private String name;
	private String artist;

	public Album(String name, String artist){

		this.name = name;
		this.artist = artist;
	}
	
	public class SongList{

		private ArrayList<Song> songs;
		
		private SongList(Song songs){

			songs = new ArrayList<>();
		}

		private boolean addSong(Song song){

			if(findSong(song.getTitle()) != null){
				
				System.out.println("This song already exists in the Album");
				return false;
			}else{
				
				songs.add(song);
				System.out.println("This song has been successfully added to the Album");
				return true;
			}
		}


		private Song findSong(String title){

			for(Song i: songs){
				
				if(i.getTitle() == title){
					
					return i;
				}
			}	
			
			return null;
		}


		private Song findSong(int trackNo){

			if(trackNo<1 && trackNo>songs.size()){

				return null;
			}else if(songs.get(trackNo) != null){

				return songs.get(trackNo);	
			}else{

				return null;
			}
		}


		
	}
}
