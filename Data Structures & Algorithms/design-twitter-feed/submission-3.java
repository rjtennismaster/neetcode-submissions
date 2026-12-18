class Twitter {
    // tweet : [timestamp, tweetId]
    Map<Integer, List<int[]>> tweets;
    Map<Integer, Set<Integer>> following;
    int time;

    public Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
        time = 0;
    }

    public void postTweet(int userId, int tweetId) {
        // add to tweets
        tweets.computeIfAbsent(userId, key -> new ArrayList<>()).add(new int[] {time++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();

        // [timestamp, tweetId, userId, idx]
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        // get everybody they're following + themselves
        Set<Integer> followees = new HashSet<>(following.getOrDefault(userId, new HashSet<>()));
        followees.add(userId);

        for (int f : followees) {
            List<int[]> fTweets = tweets.get(f);

            if (fTweets != null && !fTweets.isEmpty()) {
                int idx = fTweets.size() - 1;
                int[] tweet = fTweets.get(idx);
                maxHeap.offer(new int[] {tweet[0], tweet[1], f, idx});
            }
        }

        while (!maxHeap.isEmpty() && res.size() < 10) {
            int[] recentTweet = maxHeap.poll();
            int last = recentTweet[3];
            res.add(recentTweet[1]);

            if (--last >= 0) {
                int[] newTweet = tweets.get(recentTweet[2]).get(last);
                maxHeap.offer(new int[] {newTweet[0], newTweet[1], recentTweet[2], last});
            }
        }

        return res;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId)
            return;

        following.computeIfAbsent(followerId, key -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = following.get(followerId);

        if (followees != null)
            followees.remove(followeeId);
    }
}
