import java.awt.*;
import java.util.ArrayList;
import javax.sound.sampled.*;
import javax.swing.*;


//============================= [Class 0 : Game Score ] ==========================================
class gameScoreData {

        JLabel time;
        long startTime;
        int RecScore;
    
        gameScoreData(main m) {
            
            //HighScore label 
            m.HighScore  = new JLabel("Highest Score : "+ RecScore);
            m.HighScore.setBounds(10,130,200,36);
            m.HighScore.setForeground(Color.GREEN);
            m.HighScore.setFont(new Font("Arial", Font.BOLD, 20));
            m.add(m.HighScore);
            
            
            
            //Score Label
            m.scoreLabel = new JLabel("Ship Destroy : 0");
            m.scoreLabel.setBounds(10, 10, 200, 36);
            m.scoreLabel.setForeground(Color.GREEN);
            m.scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
            m.add(m.scoreLabel);
            
            
            //Enemy Ship number Count 
            m.shipCount = new JLabel();
            m.shipCount.setBounds(10, 50, 200, 36);
            m.shipCount.setForeground(Color.MAGENTA);
            m.shipCount.setFont(new Font("Arial", Font.BOLD, 20));
            m.add(m.shipCount);
            
            
            
            
            // Time Label
            time = new JLabel("Time Survive : ");
            time.setBounds(10, 90, 200, 36);
            time.setForeground(Color.ORANGE);
            time.setFont(new Font("Arial", Font.BOLD, 20));
            m.add(time);
            
            //start time set once
            startTime = System.currentTimeMillis();
            
            // Timer (1 second update)
            m.t = new Timer(1000, e -> {
    
                long currentTime = System.currentTimeMillis();
                long elapsed = (currentTime - startTime) / 1000; // seconds
                
                long minutes = elapsed / 60;
                long seconds = elapsed % 60;
                
                time.setText("Time Survive : " + minutes + "." + seconds );

            });
            
            m.t.start();
            new recordScore(this,m);
        }
    
       
    
    }





//======================================= [class 1 : Boom ] ===============================:
class shapes{

    int x = 0;
    int y = 5;
    int speed = 3;

    shapes (int x , int y){
        this.x = x ;
        this.y = y ; 
    }
    //for speed or movement on each obj
    void move(){
        y+=speed;
    }


    //for generate new shape on each call
    void draw(Graphics g){
        g.fillOval(x  ,y,13,13);
    }
}


// ======================================= [Class 2 : JET Bullet ] ============================== 
class fire{

    int x1 = 0;
    int y1 = 5;
    static int speed = 21;
    fire(int x1 , int y1){
        this.x1 = x1 ;
        this.y1 = y1 ; 
    }
    //for speed or movement on each obj
    void movefire(){
        y1-=speed;
        
    }


    //for generate new shape on each call
    void drawfire(Graphics g){
        g.fillRoundRect(x1, y1, 5, 20, 6, speed);
    }
}

//==================================== [class 3 : Space Ship ] ==================================:
class spaceShip {

    JLabel label1;
    int delay = 70;
    int direction = 1;
    int update = 60;
    static int value = 1;

    // static variable kyu ki baar baar disk se load naa karna paade image ko isse laag hota hai game me 
    static ImageIcon img1;
    static ImageIcon img2;

    static {
        ImageIcon a = new ImageIcon(
        spaceShip.class.getResource("/images/spaceship.png"));
        ImageIcon b = new ImageIcon(spaceShip.class.getResource("/images/SpaceShip1.PNG"));

        img1 = new ImageIcon(
            a.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)
        );

        img2 = new ImageIcon(
            b.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)
        );
    }

    spaceShip(main m, int x, int y) {

        ImageIcon img;

        // alternate image
        if (value % 2 == 0) {
            img = img2;
        } else {
            img = img1;
        }

        value++;

        // label create
        label1 = new JLabel(img);
        label1.setBounds(x, y, 100, 100);

        m.add(label1);
    }
}






// ================================== [class 4 : Astroid move]=====================================
class Astroid {

    JLabel label2;
    int x, y;
    int speed = 5;
    int update = 4;
    static long value = 1;

    static ImageIcon newIcon,newIcon1;

static{
    ImageIcon icon1 = new ImageIcon(Astroid.class.getResource("/images/astroid1.png")); // direct use
    ImageIcon icon0 = new ImageIcon(Astroid.class.getResource("/images/astroid.PNG")); // direct use

    newIcon = new ImageIcon(icon1.getImage().getScaledInstance(60,60, Image.SCALE_SMOOTH));

    newIcon1 = new ImageIcon(icon0.getImage().getScaledInstance(60,60, Image.SCALE_SMOOTH));
}


    Astroid(main m1, int x, int y) {

        this.x = x;
        this.y = y;
        ImageIcon icon ;


        if(value % 2 == 0){
            icon = newIcon;
        }else{
            icon = newIcon1;
        }
        
        value +=1;
    
        label2 = new JLabel(icon);
        label2.setBounds(x, y,90,90);
    
        m1.add(label2);
        m1.repaint();
        
    }

    void move() {
        y += speed;
        label2.setLocation(x, y);
    }
}




























//===================================== [main class]============================== 
public class main extends JPanel {
    
    JLabel label,shipCount;
    JLabel scoreLabel,HighScore;
    int spaceShipCount = 1;
    int Score = 0;  // ship Score data record 
    

    Timer tGen ,t;
    boolean check = true;
    int BossTime = 8;
    int jetFireCordinate = 3;
    boolean BoosAdd = false;
    int roundCount = 2;

    int x = 500, y = 490; // +1 left , -1 right
    
    ArrayList<shapes> Boomlist =  new ArrayList<>();  //shape obj list
    ArrayList<spaceShip> Shiplist =  new ArrayList<>();  //space ship obj list
    ArrayList<fire> Bulletlist =  new ArrayList<>();  //fire bullet obj list
    ArrayList<Astroid> Astroidlist =  new ArrayList<>();  //Astroid obj  list
    Dimension size = Toolkit.getDefaultToolkit().getScreenSize();//get screen info
    
    Clip bgClip; // audio clip add
    long clipTimePosition = 0;

    control c;  //object declare
    gameScoreData g; //object declare
    BossShip b;

    
    

// main class constructor
main(){
    setLayout(null);
    setBackground(new Color(15, 15, 15));
    addPictures(); //method 1
    
   
        spaceShip s1 = new spaceShip(this,500,0);
        Shiplist.add(s1);
    
   

    g = new gameScoreData(this);
    SpaceShipCount();
    
    
    c = new control(this); //Object  call 
    playBackgroundMusic();
    
    
    // auto generate enemy ship 
    tGen = new Timer(9000,e->{
        GenEnemy();
    });
    tGen.start();
    }  



void GenEnemy(){
        if(check == false) return;
    if(Score > 22 && BossTime <= 0 &&  BoosAdd == false){
        BossShipComming(); // method

    }else{
            // Normal Ship adding 
            if(BoosAdd == true) return;
            for(int i=0; i<=3; i++){

                int x = 250 + (int)(Math.random() * 600);
                int y = i *45;

                spaceShip s = new spaceShip(this, x, y);
                s.label1.setBounds(x, y, s.label1.getWidth(),s.label1.getHeight());
                Shiplist.add(s);

            }
            BossTime --;
            roundCount--;

            
        }
        SpaceShipCount();

        if(roundCount == 0){
            if(jetFireCordinate >= 5 && fire.speed >=25) return;
            jetFireCordinate = jetFireCordinate + 1;
            roundCount = 2;
            fire.speed += 2;
            
        }
    }


//Boss ship Adding Method 
void BossShipComming(){

    for(int i = Shiplist.size()-1; i >= 0; i--){
        spaceShip s = Shiplist.get(i);
        remove(s.label1);
    }
    Shiplist.clear(); // all ship remove when boss add
    BossShip bs =  new BossShip(this); // add bossShip
    Shiplist.add(bs);
    BossTime = 10;
    revalidate();
    repaint();
    BoosAdd = true;
    BossTime = BossTime + 4;
    
    
}


void SpaceShipCount(){
    spaceShipCount = Shiplist.size();
    shipCount.setText("EnemyShip: "+ spaceShipCount);
    
}



//====================================== [Paint area] ============================= 
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        
        Graphics2D g1 = (Graphics2D) g;
        
        // left wall
        g1.setColor(new Color(76, 129, 158));
        g1.fill3DRect(0, 0, 250,size.height, true);
        
        // right wall
        g1.setColor(new Color(76, 129, 158));
        g1.fill3DRect(1000, 0, 300,size.height, true);
        
        //har object of shapes ko jo list me hai draw karo
        g1.setColor(new Color(255,0,0));
        for(shapes s1 : Boomlist){
            s1.draw(g1);
        } 
        
        g1.setColor(new Color(170, 0, 255));
        for(fire f1 : Bulletlist){
            f1.drawfire(g1);
        }
    }
    
    // clear shape when move out of screen
   


//Method 1 : add cartoon pic on Game
    void addPictures(){
    
     // add fighter jet  photo
            ImageIcon gif = new ImageIcon(getClass().getResource("/images/Jet.PNG"));
    
            Image img = gif.getImage();
            Image resized = img.getScaledInstance(150, 140, Image.SCALE_SMOOTH);
            ImageIcon newIcon = new ImageIcon(resized);
    
            label = new JLabel(newIcon);
            label.setBounds(x,y, 150, 150);
    
            add(label);
            
            
            
    
    }
    
// Method 2 : restart method
void restartGame(){

    if(tGen != null){
        tGen.restart();
    }

    // reset flag
    check = true;

    // clear all objects
    Boomlist.clear();
    Shiplist.clear();
    Bulletlist.clear();
    Astroidlist.clear();

    removeAll();
    revalidate();
    repaint();

    // re-init systems
    g = new gameScoreData(this);
    c = new control(this);

    // reset score
    Score = 0;
    scoreLabel.setText("Ship Destroy: 0");

    // reset boss system
    BossTime = 8;
    BoosAdd = false;
    
    // reset jet position
    x = 500;
    y = 490;

    // UI re-add
    addPictures();
    restartMusic();

    spaceShipCount = 1;
    shipCount.setText("EnemyShip: "+ spaceShipCount);

    // first ship
    spaceShip s1 = new spaceShip(this,500,0);
    Shiplist.add(s1);
    
    
    repaint();
}



//Method 3 : Background music
    void playBackgroundMusic() {
        try {
            AudioInputStream audio = AudioSystem.getAudioInputStream(
                getClass().getResource("/audio.wav")
            );
            bgClip = AudioSystem.getClip();
            bgClip.open(audio);
            bgClip.loop(Clip.LOOP_CONTINUOUSLY);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

// Method 4 : pause Music

void pauseMusic() {
    if (bgClip != null && bgClip.isRunning()) {
        clipTimePosition = bgClip.getMicrosecondPosition(); // current position save
        bgClip.stop(); // pause
    }
}

void resumeMusic() {
    if (bgClip != null) {
        bgClip.setMicrosecondPosition(clipTimePosition);
        bgClip.start();
    }
}


// Method 4 : Reset background music
    void restartMusic() {
        if(bgClip != null) {
            bgClip.stop();
            bgClip.setFramePosition(0);
            bgClip.start();
        }
    }
    
    
    public static void main(String[] args) {
        JFrame frame =  new JFrame();
        frame.add(new main());
        frame. setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
}}
