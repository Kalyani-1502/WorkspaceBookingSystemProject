package com.bookingapp.interfaces;

import java.util.*;

import com.bookingapp.model.Venue;

public interface Searchable {
	List<Venue> search(String Keyword);

}
