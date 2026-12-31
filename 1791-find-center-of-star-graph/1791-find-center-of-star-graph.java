class Solution {
    public int findCenter(int[][] edges) {

    //     if (edges[0][0] == edges[1][0] ||
    //             edges[0][0] == edges[1][1]) {
    //         return edges[0][0];
    //     }

    //     return edges[0][1];

    // }


    HashMap <Integer,Integer> map = new HashMap <>();

    for(int i = 0; i < edges.length; i++){
        
        int u = edges[i][0];
        int v = edges[i][1];

        map.put(u , map.getOrDefault(u , 0) + 1);
        map.put(v , map.getOrDefault(v , 0) + 1);


    }

    int max = 0;
    int center = -1;

    for(int key : map.keySet()){

        if(map.get(key) > max){
            max = map.get(key);
            center = key;
        }

    }
        return center;
    }
}