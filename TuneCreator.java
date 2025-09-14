
/**
 * Write a description of class TuneCreator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TuneCreator
{
    private MidiPlayer player;
    
    public TuneCreator()
    {
        player = new MidiPlayer();
    }
    
    public void CreateAndPlay()
    {
        SimpleTune STune = new SimpleTune();
        STune.setInstrument(7);
        STune.addNote("C",5);
        STune.addNote("A",5);
        STune.addNote("F",5);
        player.playTune(STune);        
    }
}