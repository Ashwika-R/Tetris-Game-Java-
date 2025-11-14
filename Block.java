package FinalProjectTetris;
import java.awt.Color;

public class Block
{
	private BoundedGrid<Block> grid;
	private Location location;
	private Color color;

	public Block()
	{
		color = Color.BLUE;
		grid = null;
		location = null;
	}

	public Color getColor()
	{
		return color;
	}
	public void setColor(Color newColor)
	{
		color = newColor;
	}
	public BoundedGrid<Block> getGrid()
	{
		return grid;
	}
	public Location getLocation()
	{
		return location;
	}
	public void removeSelfFromGrid()
	{
		grid.remove(location);
		grid = null;
		location = null;
	}

	public void putSelfInGrid(BoundedGrid<Block> gr, Location loc)
	{
		grid = gr;
        location = loc;
        Block oldObj = grid.get(location);
        if (oldObj != null)
        {
            oldObj.removeSelfFromGrid(); 
        }
        grid.put(location,this);
	}

	public void moveTo(Location newLocation)
	{
		grid.remove(location);
        putSelfInGrid(grid,newLocation);
	}


	public String toString()
	{
		return "Block[location=" + location + ",color=" + color + "]";
	}
}