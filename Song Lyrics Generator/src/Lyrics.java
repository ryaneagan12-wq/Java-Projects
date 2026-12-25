import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Lyrics
{
    public static void main(String[] args)
    {
        String FilePath = ""; // input any .LRC text file here

        JFrame frame = new JFrame("Lyrics");
        JLabel label = new JLabel("Waiting...", SwingConstants.CENTER);
        frame.getContentPane().setBackground(Color.decode("")); //insert any color hex code here
        frame.add(label);
        frame.setSize(600, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        try(BufferedReader reader = new BufferedReader(new FileReader(FilePath)))
        {
            String line;
            long previous = 0;
            while((line = reader.readLine()) != null)
            {
                int bar = line.indexOf(']');
                int minute = line.indexOf(':');
                int second = line.indexOf('.');
                if (bar == -1)
                {
                    continue;
                }
                String waitTextmin = line.substring(1,minute);
                String waitTextsecond = line.substring(minute + 1,second);
                String waitTextmillisecond = line.substring(second + 1,bar);
                String lyric = line.substring(bar+1);

                int minutes = Integer.parseInt(waitTextmin);
                float seconds = Float.parseFloat(waitTextsecond);
                float milliseconds = Float.parseFloat(waitTextmillisecond);
                long current = (long) (minutes * 60000f)+ (long) (seconds * 1000f) + (long) (milliseconds * 10f);
                Thread.sleep(current - previous);
                previous = current;

                label.setFont(new Font("JetBrains Mono", Font.BOLD, 30));
                label.setText(lyric);
            }
        }
        catch(IOException | InterruptedException e)
        {
         System.out.println("Something went wrong: "+ e.getMessage());
        }
    }
}