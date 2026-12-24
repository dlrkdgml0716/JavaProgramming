class Solution {
    static long max;
    public int solution(int dist_limit, int split_limit) {
        max = 1;
        if(dist_limit == 0) return 1;
        solved(dist_limit, split_limit, 1, 1, 1);
        return (int)max;
    }
    public void solved(int dl, int sl, long node, long leaf, long floor){
        if(floor * 2 <= sl){
            max = Math.max(leaf * 2, max);
            if(node + leaf * 2 <= dl){
                solved(dl, sl, node + leaf * 2, leaf * 2, floor * 2);
            }
            else{
                long remain = dl - node;
                long child = leaf * 2;
                long fixed = child - remain;

                if(floor * 2 * 2 <= sl){
                    max = Math.max(max, fixed + remain * 2);
                }
                if(floor * 2 * 3 <= sl){
                    max = Math.max(max, fixed + remain * 3);
                }
            }
        }
        if(floor * 3 <= sl){
            max = Math.max(leaf * 3, max);

            if(node + leaf * 3 <= dl){
                solved(dl, sl, node + leaf * 3, leaf * 3, floor * 3);
            }
            else{
                long remain = dl - node;
                long child = leaf * 3;
                long fixed = child - remain;

                if(floor * 3 * 2 <= sl){
                    max = Math.max(max, fixed + remain * 2);
                }
                if(floor * 3 * 3 <= sl){
                    max = Math.max(max, fixed + remain * 3);
                }
            }
        }
    }
}
