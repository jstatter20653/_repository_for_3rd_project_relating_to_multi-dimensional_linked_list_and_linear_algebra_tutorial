package Package_92320251233_PM;

public class _5_Dimensional_coordinates {

	int _1d_coordinate;  //x
	int _2d_coordinate;  //y
	int _3d_coordinate;  //z
	int _4d_coordinate;
	int _5d_coordinate;
	
	
	public _5_Dimensional_coordinates() {
		
		_1d_coordinate = -1;  
		_2d_coordinate = -1; 
		_3d_coordinate = -1; 
		_4d_coordinate = -1;
		_5d_coordinate = -1;
		
		
	}
	
	
	public _5_Dimensional_coordinates(int _1d_coordinate, int _2d_coordinate,
	int _3d_coordinate,
	int _4d_coordinate,
	int _5d_coordinate) {
		
		this._1d_coordinate = _1d_coordinate;  
		this._2d_coordinate = _2d_coordinate; 
		this._3d_coordinate = _3d_coordinate; 
		this._4d_coordinate = _4d_coordinate;
		this._5d_coordinate = _5d_coordinate;
		
		
	}
	
	public void set_5_Dimensional_coordinates(int _1d_coordinate, int _2d_coordinate,
	int _3d_coordinate,
	int _4d_coordinate,
	int _5d_coordinate) {
		
		this._1d_coordinate = _1d_coordinate;  
		this._2d_coordinate = _2d_coordinate; 
		this._3d_coordinate = _3d_coordinate; 
		this._4d_coordinate = _4d_coordinate;
		this._5d_coordinate = _5d_coordinate;
		
		
	}
	
	public String get_coordinates_in_string_format() {
		
		
		String str = _1d_coordinate + "," +
				_2d_coordinate + "," +
				_3d_coordinate + "," +
				_4d_coordinate + "," +
				_5d_coordinate;
	
		return str;
		
	}


	public int get_1d_coordinate() {
		return _1d_coordinate;
	}


	public void set_1d_coordinate(int _1d_coordinate) {
		this._1d_coordinate = _1d_coordinate;
	}


	public int get_2d_coordinate() {
		return _2d_coordinate;
	}


	public void set_2d_coordinate(int _2d_coordinate) {
		this._2d_coordinate = _2d_coordinate;
	}


	public int get_3d_coordinate() {
		return _3d_coordinate;
	}


	public void set_3d_coordinate(int _3d_coordinate) {
		this._3d_coordinate = _3d_coordinate;
	}


	public int get_4d_coordinate() {
		return _4d_coordinate;
	}


	public void set_4d_coordinate(int _4d_coordinate) {
		this._4d_coordinate = _4d_coordinate;
	}


	public int get_5d_coordinate() {
		return _5d_coordinate;
	}


	public void set_5d_coordinate(int _5d_coordinate) {
		this._5d_coordinate = _5d_coordinate;
	}
	
	
	
}
