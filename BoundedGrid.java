package FinalProjectTetris;


import java.util.List;
import java.util.ArrayLi
public class BoundedGrid<E>
{
	private Object[][] occupantArray;
	public BoundedGrid(int rows, int cols)
	{
		occupantArray = new Object[rows][cols];
	}
	public int getNumRows()
	{
		return occupantArray.length;
	}
	public int getNumCols()
	{
		return occupantArray[0].length;
	}

    @SuppressWarnings("unchecked")
	public E get(Location loc)
	{
		return (E)occupantArray[loc.getRow()][loc.getCol()];
	}


	public E put(Location loc, E obj)
	{
		E oldOccupant = get(loc);
		occupantArray[loc.getRow()][loc.getCol()] = obj;
		return oldOccupant;
	}

	public boolean isValid(Location loc)
	{
		//hint:  use getNumRows and getNumCols

		if (loc.getRow() >= 0 && loc.getRow() < getNumRows()) {
			if (loc.getCol() >= 0 && loc.getCol() < getNumCols()) {
				return true;
			}
		}
		return false;
	}


	public E remove(Location loc)
	{
		E oldObj = get(loc);
        occupantArray[loc.getRow()][loc.getCol()] = null;
        return oldObj;
	}

	public List<Location> getOccupiedLocations()
	{
		ArrayList<Location> locs = new ArrayList<>();
        for (int i = 0; i < getNumRows(); i++)
        {
            for (int j = 0; j < getNumCols(); j++)
            {
                Location loc = new Location(i,j);
                if (get(loc) != null)
                {
                    locs.add(loc);
                }
            }
        }
        return locs;
	}
}