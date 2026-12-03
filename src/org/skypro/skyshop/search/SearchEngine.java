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

    public Searchable searchForTheMostSuitableElement(String search) throws BestResultNotFound{
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound(search);
        }
        Searchable best = null;
        int maxCount = 0;
        for (Searchable s : searchables) {
            if (s == null) continue;
            String term = s.searchTerm();
            if (term == null) continue;
            int count = 0;
            int index = 0;
            int indexString=term.indexOf(search,index);
            while (indexString!=-1){
                count++;
                index=indexString+search.length();
                indexString=term.indexOf(search,index);
            }
            if (count > maxCount) {
                maxCount = count;
                best=s;
            }
        }
        if (maxCount==0) {
            throw new BestResultNotFound(search);
        }
        return best;
    }
}
