package Package_92320251233_PM;

import java.util.ArrayList;
import java.util.LinkedList;

public class Set_Size_3d_Linked_List_Structure {

	int amount_of_x_nodes;
	int amount_of_y_nodes;
	int amount_of_z_nodes;
	LinkedList<Node_Type_One> list;
	int anti_sf;
	int total_nodes;
	int total_nodes_with_anti_sf;
	boolean is_it_a_anti_sf_2;
	boolean is_it_right_after_a_non_anti_sf_2;
	
	
	
	public Set_Size_3d_Linked_List_Structure () {
		amount_of_x_nodes = 100;
		amount_of_y_nodes = 100;
		amount_of_z_nodes = 100;
		list = new LinkedList<Node_Type_One>();
		anti_sf = 100;
		total_nodes_with_anti_sf = (amount_of_x_nodes  + 1)
				* (amount_of_y_nodes + 1) * (amount_of_z_nodes + 1)
				+ anti_sf;
		
		total_nodes = total_nodes_with_anti_sf - anti_sf;
		is_it_a_anti_sf_2 = false;
		is_it_right_after_a_non_anti_sf_2 = false;
	}
	
	public void Build_preset_up_3d_list() {
		
		for(int i = 1;i <= total_nodes; i ++){
			
			list.add(new Node_Type_One());
			
			
			
			
		}
		
		for(int i = 1; i <= anti_sf; i++) {
			
			
			list.add(new Node_Type_One());
			
		}
		
		list.get(total_nodes + 1).setIs_it_right_after_a_non_anti_sf_node(true);
		
		for(int i = total_nodes+ 1; i <= total_nodes_with_anti_sf;i++) {
			
			list.get(i).setIs_it_a_anti_sf_node(true);
			
		}
		
	}

	public void recalculate_number_of_nodes() {
		
		total_nodes = (amount_of_x_nodes  + 1)
				* (amount_of_y_nodes + 1) * (amount_of_z_nodes + 1)
				+ anti_sf;
		
		
	}
	
	public Node_Type_One traverse_3_D_Linked_List(_5_Dimensional_coordinates coord) {
		
		
		
		return null;
		
	}
	
	

	public int getAmount_of_x_nodes() {
		return amount_of_x_nodes;
	}

	public void setAmount_of_x_nodes(int amount_of_x_nodes) {
		this.amount_of_x_nodes = amount_of_x_nodes;
	}

	public int getAmount_of_y_nodes() {
		return amount_of_y_nodes;
	}

	public void setAmount_of_y_nodes(int amount_of_y_nodes) {
		this.amount_of_y_nodes = amount_of_y_nodes;
	}

	public int getAmount_of_z_nodes() {
		return amount_of_z_nodes;
	}

	public void setAmount_of_z_nodes(int amount_of_z_nodes) {
		this.amount_of_z_nodes = amount_of_z_nodes;
	}

	public LinkedList<Node_Type_One> getList() {
		return list;
	}

	public void setList(LinkedList<Node_Type_One> list) {
		this.list = list;
	}

	public void setIs_it_right_after_a_non_anti_sf_2(boolean b) {
		// TODO Auto-generated method stub
		is_it_right_after_a_non_anti_sf_2 = b;
	}

	public boolean isIs_it_right_after_a_non_anti_sf_2() {
		return is_it_right_after_a_non_anti_sf_2;
	}
	
	public boolean isIs_it_a_anti_sf_2() {
		return is_it_a_anti_sf_2;
	}

	public void setIs_it_a_anti_sf_2(boolean is_it_a_anti_sf_2) {
		this.is_it_a_anti_sf_2 = is_it_a_anti_sf_2;
	}

	

	

	

	
	
	
	
	
}

