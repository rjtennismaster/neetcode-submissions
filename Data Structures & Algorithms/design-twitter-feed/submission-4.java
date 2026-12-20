class Twitter {
    // tweet [timestamp, tweetId]
    Map<Integer, List<int[]>> tweets;
    Map<Integer, Set<Integer>> following;
    int time;

    public Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
        time = 0;
    }

    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, key -> new ArrayList<>()).add(new int[] {time++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();

        // get set of everyone they're following, then get their tweets
        Set<Integer> followedUsers = new HashSet<>(following.getOrDefault(userId, new HashSet<>()));
        followedUsers.add(userId);

        // put all their recent tweets in the res (1 each) [time, tweetId, tweeter, idx]
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for (int user : followedUsers) {
            List<int[]> userTweets = tweets.get(user);

            if (userTweets != null && !userTweets.isEmpty()) {
                int idx = userTweets.size() - 1;
                int[] userTweet = userTweets.get(idx);
                maxHeap.offer(new int[] {userTweet[0], userTweet[1], user, idx});
            }
        }

        // add stuff from heap to feed
        while (!maxHeap.isEmpty() && res.size() < 10) {
            int[] tweet = maxHeap.poll();
            res.add(tweet[1]);

            if (--tweet[3] >= 0) {
                int[] newTweet = tweets.get(tweet[2]).get(tweet[3]);
                maxHeap.offer(new int[] {newTweet[0], newTweet[1], tweet[2], tweet[3]});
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
        Set<Integer> users = following.get(followerId);

        if (users == null)
            return;

        users.remove(followeeId);
    }
}
