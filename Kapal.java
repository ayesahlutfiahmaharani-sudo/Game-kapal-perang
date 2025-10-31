import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Kapal here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class Kapal extends Actor
{
    public abstract void ambilKerusakan(int damage);
    public abstract void tambahHealth(int amount);
    public abstract void upgrade(); 
    public abstract boolean isInvulnerable();
    
}
