class Twitter {

    private int time;
    // [timestamp, tweetID]
    private final Map<Integer, List<int[]>> tweets;

    // userId --> followedUsers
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

        // get set of followed users + self
        Set<Integer> followedUsers = new HashSet<>(following.getOrDefault(userId, new HashSet<>()));
        followedUsers.add(userId);

        // [timestamp, tweetId, userId, lastTweetIdx]
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        // seed heap w/ followed peoples' most recent tweet
        for (int user : followedUsers) {
            List<int[]> userTweets = tweets.get(user);
            
            if (userTweets != null && !userTweets.isEmpty()) {
                int lastTweetIdx = userTweets.size() - 1;
                int[] lastTweet = userTweets.get(lastTweetIdx);
                maxHeap.offer(new int[] {lastTweet[0], lastTweet[1], user, lastTweetIdx});
            }
        }

        // pick top tweet, add to list, add user's next most recent tweet
        while (!maxHeap.isEmpty() && res.size() < 10) {
            int[] top = maxHeap.poll(); // timestamp, tweetId, userId, lastTweetIdx
            res.add(top[1]);

            int nextTweetIdx = top[3] - 1;

            if (nextTweetIdx >= 0) {
                int[] nextTweet = tweets.get(top[2]).get(nextTweetIdx);
                maxHeap.offer(new int[] {nextTweet[0], nextTweet[1], top[2], nextTweetIdx});
            }
        }

        return res;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }

        following.computeIfAbsent(followerId, x -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followedUsers = following.get(followerId);

        if (followedUsers != null) {
            followedUsers.remove(followeeId);
        }
    }
}
