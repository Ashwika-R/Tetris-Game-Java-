package FinalProjectTetris;


public class Tetris implements ArrowListener
{
	private BoundedGrid<Block> grid;
	private BlockDisplay display;
	private Tetrad activeTetrad;

// constructs game
	public Tetris()
	{
		grid = new BoundedGrid<Block>(20,10);
        display = new BlockDisplay(grid);
        display.setArrowListener(this);
        display.setTitle("Tetris");
        activeTetrad = new Tetrad(grid);
        display.showBlocks();
	}

	// play an instance
	public void play()
	{
		while (true)
        {
            try 
            {
                //Pause for 1000 milliseconds
                Thread.sleep(1000);
                if (activeTetrad.translate(1,0))
                {
                    display.showBlocks();
                }
                else
                {
                    clearCompletedRows();
                    activeTetrad = new Tetrad(grid);
                    display.showBlocks();
                }
            }
            catch(InterruptedException e)
            {
                //ignore
            }
        }

	}



	private boolean isCompletedRow(int row)
	{
		for (int c = 0; c < grid.getNumCols(); c++)
        {
            Location loc = new Location(row,c);
            if (grid.get(loc)==null)
            {
                return false;
            }
        }
        return true;
	}

	private void clearRow(int row)
	{
		for (int c = 0; c < grid.getNumCols(); c++)
        {
            Location loc = new Location(row,c);
            Block bl = grid.get(loc);
            bl.removeSelfFromGrid();
        }
        for (int r = row-1; r >= 0; r--)
        {
            for (int c = 0; c < grid.getNumCols(); c++)
            {
                Location loc = new Location(r,c);
                if (grid.get(loc)!=null)
                {
                    Location newLoc = new Location(r+1,c);
                    grid.get(loc).moveTo(newLoc);
                }   
            }
        }
	}


	private void clearCompletedRows()
	{
		for (int r = 0; r < grid.getNumRows(); r++)
        {
            if (isCompletedRow(r))
            {
                clearRow(r);
            }
        }
	}

    private void sleep(double duration)
	{
		final int MILLISECONDS_PER_SECOND = 1000;

		int milliseconds = (int)(duration * MILLISECONDS_PER_SECOND);

		try
		{
			Thread.sleep(milliseconds);
		}
		catch (InterruptedException e)
		{
			System.err.println("Can't sleep!");
		}
	}

	public static void main(String[] args)
	{
		Tetris ts = new Tetris();
        ts.play();
	}

	@Override
	public void upPressed() {
		activeTetrad.rotate();
        display.showBlocks();
	}

	@Override
	public void downPressed() {

		activeTetrad.translate(1,0);
        display.showBlocks();
		
	}

	@Override
	public void leftPressed() {

		activeTetrad.translate(0,-1);
        display.showBlocks();
	}

	@Override
	public void rightPressed() {

		activeTetrad.translate(0,1);
        display.showBlocks();
	}
}
