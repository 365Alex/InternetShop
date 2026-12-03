package org.skypro.skyshop.searchable;

public interface Searchable {
   String searchTerm();
   String getContentType();
   String getName();
   default String getStringRepresentation(){
      return getName() + " - " + getContentType();
   }
}
