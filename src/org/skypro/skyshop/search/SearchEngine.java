package org.skypro.skyshop.search;

import org.skypro.skyshop.searchable.Searchable;

public class SearchEngine {
    private final Searchable[] searchables;
    private int size = 0;

    public SearchEngine(int count){
        searchables = new Searchable[count];
    }

    public void add(Searchable name){
        if (size < searchables.length){
            searchables[size++] = name;
        }else {
            System.out.println("превышен лимит");
        }
    }

    private Searchable[] search(String search){
        Searchable[] results = new Searchable[5];
        int count =0;
        for (Searchable item : searchables) {
            if (item != null && item.searchTerm().contains(search)){
                if (count < results.length){
                    results[count++] = item;
                }else {
                    break;
                }
            }
        }
        return results;
    }

    public void printSearchResult(String name){
        Searchable[] results = search(name);
        for(Searchable item : results){
            if (item != null){
                System.out.println(item.searchTerm());
            }
        }
    }

    private Searchable searchingForTheMostSuitableElement(String search) throws BestResultNotFound{
        Searchable searchable = null;

        int maxCount = 0;
        for (Searchable a : searchables) {
            int count = 0;
            int index = 0;
            int substringIndex = a.searchTerm().indexOf(search, index);
            if (a != null) {
                while (substringIndex != -1) {
                    count++;
                    index = substringIndex + search.length();
                    substringIndex = a.searchTerm().indexOf(search, index);
                }
            }
            if (maxCount < count){
                maxCount = count;
                searchable = a;
            }
        }
        if (maxCount == 0){
            throw new BestResultNotFound();
        }
        return searchable;
    }

    public void bestResultNotFound(String search){
        try {
            searchingForTheMostSuitableElement(search);
        }catch (BestResultNotFound e){
            System.out.println("товар с именем: "+ search + " не найден " + e.getMessage());
        }
    }
}
