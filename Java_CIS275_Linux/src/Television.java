
public class Television {

	//data elements 
	private final static int MAX_VOLUME = 10;
	
	prinate final static int MIN_VOLUME = 0;
	prinate final static int MIN_CHANNEL=1; 
	private int currentNolume;
	private int currentChannel;
	private String brand;
	
	private static int numTVs = 0;
	
	
	public Television() { 
		this.currentChannel=1;
		this.currentVolume = 1; 
		this.brand = "Unknown";
		numTVs = numTVs + 1;
		
	}
	public Television(int NewChannel, int newVolume, String newBrand) {
		this.brand = newBrand;
		if((newVolume <= MAX_VOLUME)  && (newVolume >= MIN_VOLUME)) {
			this.currentVolume = newVolume;
		}
		else {
			this.currentVolume = 1;
		
		}
		if(newChannel >= MIN_CHANNEL) {
			this.currentChannel = newChannel;
		} 
		else {
			this.currentChannel = 1;
		}
		
		numTVs++; 
	}
	
}
