import java.io.*;
import javax.swing.Timer;


class recordScore{
    int oldScore;
    recordScore(gameScoreData sd,main m){
        // Read High Score form file and show on game
        try{
            BufferedReader bfr = new BufferedReader(new FileReader("Score.txt"));
            
            String str = bfr.readLine();
            
            if(str != null){
                sd.RecScore = Integer.parseInt(str.trim());

                m.HighScore.setText(
                    "Highest Score : " + sd.RecScore
                );
                m.HighScore.revalidate();
                m.HighScore.repaint();
            }

            

        }catch(Exception e){
            System.out.println(e);
        }


        Timer tRec = new Timer(1000, e->{

            oldScore = sd.RecScore;
            int newScore = m.Score;

    //Write or Update high Score to file
            if(newScore > oldScore){
                try {
    
                    FileWriter fw = new FileWriter("Score.txt");
                    fw.write(String.valueOf(newScore));
                    fw.close();

                    sd.RecScore = newScore;
                    m.HighScore.setText("Highest Score : "+ oldScore);
                    m.HighScore.revalidate();
                    m.HighScore.repaint();
            
                    
            
                } catch (IOException e1) {
                       
                    System.out.println("File write unsuccessfull due to : " + e1);
                }


                }
        });
        tRec.start();


    }      
}


    
