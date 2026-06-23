import java.awt.Image;
import javax.swing.ImageIcon;




class BossShip extends spaceShip{

    static ImageIcon img1;
    static ImageIcon img2;
    static int valuUp = 1;

    static{
        ImageIcon a = new ImageIcon(
            spaceShip.class.getResource("/images/BossShip.PNG")
        );
        ImageIcon b = new ImageIcon(
            spaceShip.class.getResource("/images/BossShip2.png")
        );

        img1 = new ImageIcon(
            a.getImage().getScaledInstance(400,300,Image.SCALE_SMOOTH)
        );

        img2 = new ImageIcon(
            b.getImage().getScaledInstance(250,300,Image.SCALE_SMOOTH)
        );
    }

    BossShip(main m){
        super(m,500,0);
        
        delay = 50;
        update = 2000;

        ImageIcon img3;

        if(valuUp % 2 ==0){
            img3=img1;
            label1.setIcon(img3);
            label1.setBounds(500,0,250,300);

        }else{
            img3 = img2;
            label1.setIcon(img3);
            label1.setBounds(500,-35,250,300);
        }

        valuUp++;





        
    }
}




















  
