class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count=new int[26];
        int maxf=0;
        for(char task:tasks)
        {
            count[task-'A']++;
            maxf=Math.max(maxf,count[task-'A']);
        }
        int remainingTask=0;
        for(int i=0;i<26;i++)
        {
            if(count[i]==maxf)
                remainingTask++;
        }
        return Math.max(tasks.length,(maxf-1)*(n+1)+remainingTask);

    }
}
