package com.nit.PracticeTask_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class MusicPlayer 
{
	@Autowired
	@Qualifier("speaker1")
	private Speaker speaker;
	@Autowired
	@Qualifier("amplifier1")
	private Amplifier amplifier;
	
	public void playMusic()
	{
		amplifier.boostSignal();
		speaker.playSound();
		System.out.println("Music is now Playing..");
	}

}
