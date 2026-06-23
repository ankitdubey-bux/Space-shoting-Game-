import java.awt.event.*;
import javax.swing.*;
import javax.swing.JOptionPane;



// ================================[ Class 1 : Button Control ] ===================================
class gameButton{
    gameButton( control c,main m){

        // restart buttom 
        JButton btn = new JButton("Restart");
    
                btn.setBounds(1060, 200, 120, 40);
                m.add(btn);
    
                btn.addActionListener(e -> {
                    c.stopGame();
                    m.restartGame();
                });

        // Stop Button
        JButton stop = new JButton("pause");
                
                stop.setBounds(1060, 250, 120, 40);
                m.add(stop);
                
                stop.addActionListener(e -> {
                    c.stopGame();
                    
                });
                
        // Play Button     
        JButton play = new JButton("resume");
                
                play.setBounds(1060, 300, 120, 40);
                m.add(play);
                
                play.addActionListener(e -> {
                    c.StartGame();
                    
                });
        // Exist Button       
        JButton exist = new JButton("Exist");
                
                exist.setBounds(1060, 350, 120, 40);
                m.add(exist);
                
                exist.addActionListener(e -> {
                    System.exit(0);
                    
                });

                

                
        // Music on & off button
        JToggleButton musicToggle = new JToggleButton("Mute Music");

        musicToggle.setBounds(1060, 400, 120,40);
        m.add(musicToggle);

        musicToggle.addActionListener(e -> {
    
            if (musicToggle.isSelected()) {
                musicToggle.setText("Play Music");
                m.resumeMusic();
                
            } else {
                musicToggle.setText("Mute Music");
                m.pauseMusic(); 
                
            }

            m.requestFocus(); 
    
        });
            }

}






























// ============================= [Class 2 : Game Logic] ====================================

class control {
    Timer t1, t2;

    public main m;
    int BoomDelay = 6;
    int AstroidDelay = 21;
    int BulletDelay = 4;

    control(main m) {
        this.m = m;
        JetPossition();
        
        new gameButton(this,m);
        GameLoop();   
        GameLoop2();
        


        
    }
    
    // jet bullet move
    
    
    
    void GameLoop(){
        // game control main timer
                    t1 = new Timer(100,e->{
                        ShipMovement1();
                        AstroidGen();
                        jetfiring();
                        ShipBoomArea();
                        //collesion mehtod 
                        bulletColBoom();
                        BulletColShip();
                        JetColBoom();
                        bulletAstroidCollison();
                        //clean method
                       
                        cleanShapes();
                        cleanAstroid();
                        m.repaint();
                        
                        
                    });
                    t1.start();
                }
                


        void GameLoop2(){
                t2 = new Timer(10,e->{ 
                    
                    // fire bullet jet
                BulletDelay --;
                if(BulletDelay <=0){
                    for (fire f : m.Bulletlist) {
                        f.movefire(); 
                        BulletDelay = 4;
                    }
                }


                    //  astroid movement
                    for (int i = m.Astroidlist.size() - 1; i >= 0; i--) {
                        Astroid a = m.Astroidlist.get(i);
                        a.move();
                        
                    }
                    m.repaint();

                    // boom movement
                    for( shapes s  : m.Boomlist){
                        s.move();
                    }
                    cleanFire();

                });
                t2.start();   


            }
            
         
       
    //Spce Ship area for boom generation
        void ShipBoomArea(){
            

            BoomDelay--;
            for (spaceShip ship : m.Shiplist) {

                if(ship instanceof BossShip){
                    int minX = ship.label1.getX();
                    int maxX = ship.label1.getX() + ship.label1.getWidth();
                    
                    int x = minX + ((int) (Math.random() * (maxX - minX)));
                    int y = ship.label1.getY() + ship.label1.getHeight();
                    m.Boomlist.add(new shapes(x, y));


                }else if(BoomDelay <= 0){
                    int minX = ship.label1.getX();
                    int maxX = ship.label1.getX() + ship.label1.getWidth() - 25;
                    
                    int x = minX + ((int) (Math.random() * (maxX - minX)));
                    int y = ship.label1.getY() + ship.label1.getHeight();
                    m.Boomlist.add(new shapes(x, y));
                    
                }

        }
        if (BoomDelay <= 0) {
            BoomDelay = 6;
        }

        }








        
        //  astroid generate
        void AstroidGen() {
            AstroidDelay --;
            if(AstroidDelay <=0){
                int x = 250 + (int) (Math.random() * 600);
                m.Astroidlist.add(new Astroid(m, x, 0));
                AstroidDelay = 21;
            }
        }
             
        
    // all timer stop karta hai ye method
        void stopGame(){
            m.check = false;
                    
            t1.stop();
            t2.stop();
            m.tGen.stop();
            m.t.stop();
           
        }


        void StartGame(){
            m.check = true;
            t1.start();
            t2.start();
            JetPossition();
            m.tGen.start();
            m.t.start();

        }



   
        // clean boom from screen method 
        void cleanShapes(){
            for(int i = m.Boomlist.size()-1; i>=0; i--){
                if(m.Boomlist.get(i).y > m.getHeight()){
                     m.Boomlist.remove(i);
                }
                    
            }
        }


        
        
        // clean fire bullet from screen
        void cleanFire(){
            for(int i = m.Bulletlist.size()-1; i>=0; i--){
                fire f = m.Bulletlist.get(i);
                    
                if(f.y1 < -20){
                    m.Bulletlist.remove(i);
                }
            }
        }




            // clean Astroid from screen
        void cleanAstroid(){
            for(int i = m.Astroidlist.size()-1; i>=0; i--){
                Astroid a = m.Astroidlist.get(i);
        
                if(a.y > m.getHeight()){
                    m.remove(a.label2);   
                    m.Astroidlist.remove(i);
                }
            }
        }
    
    
    
    
    // Method 2 : bullet and boom collison logic method 
    void bulletColBoom(){
        for (int i = m.Boomlist.size() - 1; i >= 0; i--) {
            shapes s = m.Boomlist.get(i);
            
            int sx = s.x;
            int sy = s.y;
            
            for (int j = m.Bulletlist.size() - 1; j >= 0; j--) {
                fire f = m.Bulletlist.get(j);
                
                int fx = f.x1;
                int fy = f.y1;
                
                if (fx + 5 >= sx &&
                    fx <= sx + 25 &&
                    fy + 20 >= sy &&
                    fy <= sy + 15) {
                        
                        m.Boomlist.remove(i);
                        m.Bulletlist.remove(j);
                        break;
                    }
                }
            }
        }
        
        
        
        


        // Method 2.0 : bullet and boom collison logic method 
        void bulletAstroidCollison(){
            
            for (int i = m.Astroidlist.size() - 1; i >= 0; i--) {
                
                Astroid s = m.Astroidlist.get(i);
                
                int sx = s.x;
                int sy = s.y;
                
                for (int j = m.Bulletlist.size() - 1; j >= 0; j--) {
                    
                    fire f = m.Bulletlist.get(j);
                    
                    int fx = f.x1;
                    int fy = f.y1;
                    
                    if (fx + 5 >= sx &&
                        fx <= sx + 90 &&
                        fy + 20 >= sy &&
                        fy <= sy + 90) {

                            
                            s.update -=1;
                            m.Bulletlist.remove(j);

                        if(s.update <= 0){
        
                            // remove asteroid from screen
                            m.remove(s.label2);
                            
                            // remove from list
                            m.Astroidlist.remove(i);
                            
                            // remove bullet
                        }
                        
                        m.repaint();
                        
                        break;
                    }
                }
            }
        }






        //  Method 3 : Jet fire bullet number cordinate
        void jetfiring(){ 
        int[] arry = {75,65,85,55,95};
        int jetXmin = m.label.getX();
        
        for (int i = 0; i <m.jetFireCordinate; i++) {
            int x = jetXmin + arry[i];
            int y = m.label.getY();
            m.Bulletlist.add(new fire(x, y));
        }
    }




    
    // Method 4 : SpaceShip movement automatic
    void ShipMovement1(){
        for (spaceShip ship : m.Shiplist) {
            int x = ship.label1.getX();
            
                    ship.delay--;
    
                    if (ship.delay <= 0) {
                        ship.direction = (Math.random() < 0.5) ? -1 : 1;
                        ship.delay = 50;
                    }

                    if(ship instanceof BossShip){
                        if (x >= 710) ship.direction = -1;
                        if (x <= 260) ship.direction = +1;

                        ship.label1.setBounds(x + (8 * ship.direction), ship.label1.getY(), ship.label1.getWidth(),ship.label1.getHeight());
                        
                        
                    }else{
                        if (x >= 880) ship.direction = -1;
                        if (x <= 250) ship.direction = 1;
                    

                    ship.label1.setBounds(x + (10 * ship.direction), ship.label1.getY(), ship.label1.getWidth(),ship.label1.getHeight());
                    }
                }
            }
           
            


            
        //Method 5: Collision of jet vs boom   
            void JetColBoom(){
                int jetCenterX = m.label.getX() + 75;
                int jetCenterY = m.label.getY() + 75;
                int jetRadius = 35;
                
                for (shapes s : m.Boomlist) {
    
                    int boomCenterX = s.x + 7;
                    int boomCenterY = s.y + 7;
                    int boomRadius = 7;
                    
                    double distance = Math.sqrt(
                            Math.pow(jetCenterX - boomCenterX, 2) +
                            Math.pow(jetCenterY - boomCenterY, 2)
                    );
    
                    if (distance <= (jetRadius + boomRadius)) {
                        gameOver();
                        return;
                    }
                }
    


            //Astroid collison jet
                for(Astroid a : m.Astroidlist){
                    
                    int AstroidX = a.x + 35;
                    int AstroidY = a.y + 35;
                    int AstroRadious = 35;
                    
                    double distance = Math.sqrt(
                        Math.pow(jetCenterX - AstroidX, 2) +
                    Math.pow(jetCenterY - AstroidY, 2)
                );
                
                if (distance <= (jetRadius + AstroRadious)) {
                    gameOver();
                    return;
                }
            }                
        }
        
        


        
        // Method 6: bullet collison with space ship
        void BulletColShip(){
            for (int i = m.Shiplist.size()-1; i >= 0; i--) {
                spaceShip s1 = m.Shiplist.get(i);
                
                int shipX = s1.label1.getX();
                    int shipY = s1.label1.getY();
                    int shipW = s1.label1.getWidth();
                    int shipH = s1.label1.getHeight();
                    
                    for (int j = m.Bulletlist.size() - 1; j >= 0; j--) {
                        fire b1 = m.Bulletlist.get(j);
    
                        int bulletX = b1.x1;
                        int bulletY = b1.y1;
                        
                        if (bulletX < shipX + shipW &&
                                bulletX + 5 > shipX &&
                                bulletY < shipY + shipH &&
                                bulletY + 20 > shipY) {
                                    
                               s1.update -=1;
                               m.Bulletlist.remove(j);
    
                        if(s1.update <= 0){
                            m.remove(s1.label1);
                            m.Shiplist.remove(i);

                            if(s1 instanceof BossShip){
                                m.Score += 20;
                                m.BossTime = 5;
                                m.BoosAdd = false;
                            }else{
                                m.Score +=1;

                            }
            
                            m.shipCount.setText("Enemy Ship : "+ m.Shiplist.size());
                            updateScore(m.Score);
                            m.repaint();
                            m.revalidate();
                            break;
                        }
                    }
                }
            }
           
        }



        void updateScore(int Score){
            m.scoreLabel.setText("Ship Destroy: "+ Score);
        }
        


        
        // Method 7: fighter jet movement
        void JetPossition() {
            for(KeyListener k : m.getKeyListeners()){
                m.removeKeyListener(k);
            }
            m.addKeyListener(new KeyAdapter() {
                
            public void keyPressed(KeyEvent e) {
                
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    m.x -= 40;
                    if (m.x <= 250) m.x = 250;
                }
                
                if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    m.x += 40;
                    if (m.x + 150 >= 1000) m.x = 1000 - 150;
                }
                
                m.label.setBounds(m.x, m.y, 150, 150);
            }
        });
        
        m.setFocusable(true);
        m.requestFocus();
    }
 
    
   

    
    
    // game over and restart
    void gameOver() {

        stopGame();
    
        int option = JOptionPane.showConfirmDialog(
            m,
            "GAME OVER 💀\nRestart Game?",
            "Game Over",
            JOptionPane.YES_NO_OPTION
        );
    
        if(option == JOptionPane.YES_OPTION){
            m.restartGame();   // restart call
        }else{
            stopGame();
        }
    }
    
    
    

  
    

    



   
    
}
