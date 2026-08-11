package com.nit.PracticeTask_1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MusicSystemMain 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new AnnotationConfigApplicationContext(MusicConfig.class);
        
        MusicPlayer amp =  context.getBean(MusicPlayer.class);
        amp.playMusic();
    }
}
