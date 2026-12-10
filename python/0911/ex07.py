numbers = [1,2,3,4,5,6,7,8,9,1,2,3,4,5,1,2,3,4]
counter = {}

for number in numbers:
    if number in counter:
        counter[number] = counter[number] + 1
    else:
        counter[number]=1
print(counter)

character = {
    "name": "기사",
    "level": 12,
    "items":{
        "sword": "불꽃의 검",
        "armor": "풀플레이트"
        },
    "skill":["베기", "세게 베기", "아주 세게 베기"]
}

for key in character:
    if type(character[key]) is dict:
        for item_key in character[key]:
            print(item_key, ":", character[key][item_key])
    elif type(character[key]) is list:
        for skill in character[key]:
            print(key, ":", skill)
    else:
        print(key, ":", character[key])