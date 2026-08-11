package com.nit.SpringCoreCustomeAnnotationTask_4;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "----- Book Details -----");
        
        Class<Book> book = Book.class;
        
        BookInfo info = book.getAnnotation(BookInfo.class);
        System.out.println("Title : "+info.title());
        System.out.println("Author : "+info.author());
        System.out.println("Price : "+info.price());
    }
}
