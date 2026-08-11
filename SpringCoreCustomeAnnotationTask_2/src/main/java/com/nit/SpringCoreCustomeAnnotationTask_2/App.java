package com.nit.SpringCoreCustomeAnnotationTask_2;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "----- Movie Details -----");
        
        Class<Movie> mv = Movie.class;
        MovieInfo movie = mv.getAnnotation(MovieInfo.class);
        
        System.out.println("Movie Name : "+movie.movieName());
        System.out.println("Director : "+movie.director());
        System.out.println("Release Year : "+movie.releaseYear());
        
    }
}