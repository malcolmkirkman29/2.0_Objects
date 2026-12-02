//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
//Very infrequently the third astronaut doesn't show up and I can't figure out why, but it usually works

//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

   //Variable Definition Section
   //Declare the variables used in the program 
   //You can set their initial values too

	int randomDY = (int)(Math.random()*10)+1;
	int randomDX = (int)(Math.random()*10)+1;

	int randomY = (int)(Math.random()*350)+100;
	int randomX = (int)(Math.random()*500)+100;


   //Sets the width and height of the program window
	final int WIDTH = 1000;
	final int HEIGHT = 700;

   //Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
   public JPanel panel;
   
	public BufferStrategy bufferStrategy;
	public Image astroPic;
	public Image galaxyPic;
	public Image asteroidPic;

   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
	public Astronaut astro;
	public Astronaut astro2;
	public Astronaut astro3;

	public Asteroid asteroid1;


   // Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method  
	}


   // Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public BasicGameApp() {
      
      setUpGraphics();
       
      //variable and objects
      //create (construct) the objects needed for the game and load up 
		astroPic = Toolkit.getDefaultToolkit().getImage("astronaut.png"); //load the picture
		astro = new Astronaut(10,100);
		astro2 = new Astronaut(500,500);
		astro3 = new Astronaut(randomX, randomY);

		asteroid1 = new Asteroid(600,0);
		asteroidPic = Toolkit.getDefaultToolkit().getImage("asteroid.png"); //load the picture


		galaxyPic = Toolkit.getDefaultToolkit().getImage("Galaxy.jpg");


	}// BasicGameApp()

   
//*******************************************************************************
//User Method Section
//
// put your code to do things here.

   // main thread
   // this is the code that plays the game after you set things up
	public void run() {
		System.out.println(randomX);
		System.out.println(randomY);

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}


	public void moveThings()
	{
      //calls the move( ) code in the objects

		astro.move(20,10);
		astro2.move(20,randomDY*2);
		astro3.move(randomDX*2, randomDY*2);

		asteroid1.move(-2,5);
		crashing();


	}

	private void crashing(){
		//Collision for astro and astro2
		if(!astro.hitbox.intersects(astro2.hitbox)){
			astro.isCrashing = false;
		}

		if(astro.hitbox.intersects(astro2.hitbox) && astro.isCrashing == false && astro2.isAlive == true) {
			//Make astro2 die
			astro2.isAlive = false;

			//Getting bigger
//			astro.width = astro.width + 50;
//			astro.height = astro.height + 50;
//			astro2.width = astro.width + 50;
//			astro2.height = astro.height + 50;

			//Speeding up
//			if (astro.dy > 0) {
//				astro.dy = astro.dy + 1;
//				astro2.dy = astro2.dy + 1;
//			}
//			if (astro.dy < 0) {
//				astro.dy = astro.dy - 1;
//				astro2.dy = astro2.dy - 1;
//			}
//
//			if (astro.dx > 0) {
//				astro.dx = astro.dx + 1;
//				astro2.dx = astro2.dx + 1;
//			}
//			if(astro.dx<0){
//			astro.dx = astro.dx - 1;
//			astro2.dx = astro2.dx - 1;
//			}

			//Bouncing off eachother
			astro.dy = -astro.dy;
			astro.dx = -astro.dx;
			astro2.dy = -astro2.dy;
			astro2.dx = -astro2.dx;




			astro.isCrashing = true;

		}

		//Collision for astro2 and astro3
		if(!astro2.hitbox.intersects(astro3.hitbox)){
			astro2.isCrashing = false;
		}

		if(astro2.hitbox.intersects(astro3.hitbox) && astro2.isCrashing == false && astro2.isAlive == true) {

			//Getting bigger
//			astro.width = astro.width + 50;
//			astro.height = astro.height + 50;
//			astro2.width = astro.width + 50;
//			astro2.height = astro.height + 50;

			//Speeding up
//			if (astro2.dy > 0) {
//				astro2.dy = astro2.dy + 1;
//				astro3.dy = astro3.dy + 1;
//			}
//			if (astro2.dy < 0) {
//				astro2.dy = astro2.dy - 1;
//				astro3.dy = astro3.dy - 1;
//			}
//
//			if (astro2.dx > 0) {
//				astro2.dx = astro2.dx + 1;
//				astro3.dx = astro3.dx + 1;
//			}
//			if(astro2.dx<0){
//				astro2.dx = astro2.dx - 1;
//				astro3.dx = astro3.dx - 1;
//			}

			//Bouncing off eachother
			astro2.dy = -astro2.dy;
			astro2.dx = -astro2.dx;
			astro3.dy = -astro3.dy;
			astro3.dx = -astro3.dx;


			astro2.isCrashing = true;

		}

		//Collision for astro1 and astro3
		if(!astro.hitbox.intersects(astro3.hitbox)){
			astro3.isCrashing = false;
		}

		if(astro.hitbox.intersects(astro3.hitbox) && astro3.isCrashing == false) {

			//Getting bigger
//			astro.width = astro.width + 50;
//			astro.height = astro.height + 50;
//			astro2.width = astro.width + 50;
//			astro2.height = astro.height + 50;

			//Speeding up
//			if (astro.dy > 0) {
//				astro.dy = astro.dy + 1;
//				astro3.dy = astro3.dy + 1;
//			}
//			if (astro.dy < 0) {
//				astro.dy = astro.dy - 1;
//				astro3.dy = astro3.dy - 1;
//			}
//
//			if (astro.dx > 0) {
//				astro.dx = astro.dx + 1;
//				astro3.dx = astro3.dx + 1;
//			}
//			if(astro.dx<0){
//				astro.dx = astro.dx - 1;
//				astro3.dx = astro3.dx - 1;
//			}

			//Bouncing off eachother
			astro.dy = -astro.dy;
			astro.dx = -astro.dx;
			astro3.dy = -astro3.dy;
			astro3.dx = -astro3.dx;


			astro3.isCrashing = true;
		}
	}



	//Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }


	//paints things on the screen using bufferStrategy
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);
		//start coding from here

      //draw the image of the astronaut
		g.drawImage(galaxyPic, 0, 0, WIDTH, HEIGHT, null);
		g.drawImage(astroPic, astro.xpos, astro.ypos, astro.width, astro.height, null);
		if(astro2.isAlive == true){
			g.drawImage(astroPic, astro2.xpos, astro2.ypos, astro2.width, astro2.height, null);
			g.drawRect(astro2.hitbox.x, astro2.hitbox.y, astro2.hitbox.width, astro2.hitbox.height);
		}
		g.drawImage(astroPic, astro3.xpos, astro3.ypos, astro3.width, astro3.height, null);
		g.drawRect(astro.hitbox.x, astro.hitbox.y, astro.hitbox.width, astro.hitbox.height);
		g.drawRect(astro3.hitbox.x, astro3.hitbox.y, astro3.hitbox.width, astro3.hitbox.height);
		g.drawImage(asteroidPic, asteroid1.xpos, asteroid1.ypos, asteroid1.width, asteroid1.height, null);


		//end coding here
		g.dispose();

		bufferStrategy.show();
	}
}