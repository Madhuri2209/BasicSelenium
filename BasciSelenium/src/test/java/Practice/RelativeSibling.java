package Practice;

public class RelativeSibling {

	public static void main(String[] args) {
		
//		Sibling Function:
//			----------------
//			http://1.In order to move from 1 child to another child we go for sibling function
//			http://2.In siblings() we have 2 types
//			  1.following-sibling
//			  2.preceding-sibling

//			following-sibling:
//			-----------------
//			  If an element is present on the leftside of the table and rightside the static element in html tree structure is called as following sibling.

//			 syntax: /following-sibling::htmltag
			           
//			      ::->scope resolution operator

//			write a xpath to locate the movie collection of kantara
//			=//td[.='Kanthara']/following-sibling::td[1]
//
//			write a xpath to locate movie collection of RRR
//			//td[.='RRR']/following-sibling::td[1]
//
//			slno to collection
//			//td[text()='1']/following-sibling::td[text()='10cr']


//			preceding sibling:
//			------------------
//			If the element is present in the leftside of the table and starts(present) right before the static element in the html tree structure is called as preceding-sibling.
//
//			synatx:
//			------- 
//			/preceding-sibling::htmltag
//
//			write a xpath locate the serial number of the movie kgf2.
//			=//td[.='KGF2']/preceding-sibling::td[1]
//
//			write a xpath locate the serial number of the movie kantara.
//			=//td[.='Kanthara']/preceding-sibling::td[1]
		
	}

}
