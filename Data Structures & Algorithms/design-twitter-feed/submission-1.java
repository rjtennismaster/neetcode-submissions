class Twitter {
    private int time;
    private final Map<Integer, List<int[]>> tweets; // tweet [time, tweetId]
    private final Map<Integer, Set<Integer>> following;

    public Twitter() {
        time = 0;
        tweets = new HashMap<>();
        following = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, x -> new ArrayList<>()).add(new int[] {time++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();

        // get the followed users + this user
        Set<Integer> followedUsers = new HashSet<>(following.getOrDefault(userId, new HashSet<>()));
        followedUsers.add(userId);

        // add all followed users' latest tweet to heap [time, tweetId, userId, idx]
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for (int user : followedUsers) {
            List<int[]> userTweets = tweets.get(user);

            if (userTweets != null && !userTweets.isEmpty()) {
                int idx = userTweets.size() - 1;
                int[] latestTweet = userTweets.get(idx);
                maxHeap.offer(new int[] {latestTweet[0], latestTweet[1], user, idx});
            }
        }

        // get latest tweet, add to res, add next latest tweet from that user
        while (!maxHeap.isEmpty() && res.size() < 10) {
            int[] topTweet = maxHeap.poll();
            res.add(topTweet[1]);

            int nextIdx = topTweet[3] - 1;
            if (nextIdx >= 0) {
                int[] nextTweet = tweets.get(topTweet[2]).get(nextIdx);
                maxHeap.offer(new int[] {nextTweet[0], nextTweet[1], topTweet[2], nextIdx});
            }
        }

        return res;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId)
            return;

        following.computeIfAbsent(followerId, x -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followedUsers = following.get(followerId);

        if (followedUsers != null)
            followedUsers.remove(followeeId);
    }
}
