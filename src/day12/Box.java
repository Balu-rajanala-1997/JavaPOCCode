package day12;

public class Box {

	double width, height, depth;
	
	Box()  // 1  // Default constructor
	{
		/*width=0;
		height=0;
		depth=0;
		*/
		width=height=depth=0;
		
	}
	
	Box(double w, double h, double d)  // 2 // Parameterized constructor
	{
		width=w;
		height=h;
		depth=d;
	}
	
	Box(double len)   // 3  // Parameterized constructor
	{
		width=height=depth=len;
	}
	
	
	double volume()    // normal construcor
	{
		return (width*height*depth);
	}
	
	
	
}
