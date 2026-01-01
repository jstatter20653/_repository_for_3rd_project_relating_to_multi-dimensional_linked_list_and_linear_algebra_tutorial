package Package_92320251233_PM;

public class Node_Type_One {

	int row_location;
	int column_location;
	_5_Dimensional_coordinates _5_d_coord;
	boolean is_it_a_anti_sf_node;
	boolean is_it_right_after_a_non_anti_sf_node;
	
	public Node_Type_One(int row_location, int column_location) {
		
		this.row_location = row_location;
		this.column_location = column_location;
		is_it_a_anti_sf_node = false;
		is_it_right_after_a_non_anti_sf_node = false;
		//stopped here 12-31-2025  3:17pm
	}
	
public Node_Type_One() {
		
		this.row_location = 0;
		this.column_location = 0;
		is_it_a_anti_sf_node = false;
		is_it_right_after_a_non_anti_sf_node = false;
	}

public int getRow_location() {
	return row_location;
}

public void setRow_location(int row_location) {
	this.row_location = row_location;
}

public int getColumn_location() {
	return column_location;
}

public void setColumn_location(int column_location) {
	this.column_location = column_location;
}

public _5_Dimensional_coordinates get_5_d_coord() {
	return _5_d_coord;
}

public void set_5_d_coord(_5_Dimensional_coordinates _5_d_coord) {
	this._5_d_coord = _5_d_coord;
}

public boolean isIs_it_a_anti_sf_node() {
	return is_it_a_anti_sf_node;
}

public void setIs_it_a_anti_sf_node(boolean is_it_a_anti_sf_node) {
	this.is_it_a_anti_sf_node = is_it_a_anti_sf_node;
}

public boolean isIs_it_right_after_a_non_anti_sf_node() {
	return is_it_right_after_a_non_anti_sf_node;
}

public void setIs_it_right_after_a_non_anti_sf_node(boolean is_it_right_after_a_non_anti_sf_node) {
	this.is_it_right_after_a_non_anti_sf_node = is_it_right_after_a_non_anti_sf_node;
}
	
	
	
}
