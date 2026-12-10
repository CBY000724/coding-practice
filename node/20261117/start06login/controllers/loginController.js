const asyncHandler = require("express-async-handler");
const User = require("../models/userModel");
const bcrypt = require("bcrypt");

const getRegister = (req, res) => {
  res.render("register");
};

const registerUser = asyncHandler(async (req, res) => {
  const { username, password, password2 } = req.body;
  if (!username || !password || password !== password2) {
    return res.status(400).send("아이디와 비밀번호를 확인해 주세요.");
  }

  if (User.findOne({ username })) {
    return res.status(409).send("이미 사용 중인 아이디입니다.");
  }

  const hashedPassword = await bcrypt.hash(password, 10);
  const user = User.create({ username, password: hashedPassword });
  return res.status(201).json({
    message: "Register successful",
    user: { _id: user._id, username: user.username },
  });
});

const getLogin = (req, res) => {
  res.render("home");
};

const loginUser = asyncHandler(async (req, res) => {
  const { username, password } = req.body;
  const user = User.findOne({ username });

  if (!user) {
    return res.status(401).json({ message: "일치하는 사용자가 없습니다." });
  }

  const isMatch = await bcrypt.compare(password, user.password);
  if (!isMatch) {
    return res.status(401).json({ message: "비밀번호가 일치하지 않습니다." });
  }

  return res.redirect("/contacts");
});

const logout = (req, res) => {
  return res.redirect("/");
};

module.exports = { getRegister, registerUser, getLogin, loginUser, logout };
