# txtgame

一个用 Java 写的控制台文字格斗游戏。注册 / 登录后创建角色，分配属性点，与随机出现的敌人进行回合制战斗。

## 功能

- 注册 / 登录：用户名、密码格式校验，登录需要输入随机验证码，密码输错 3 次会禁用账号
- 角色创建：20 点属性自由分配到生命 / 攻击 / 防御
- 回合制战斗：普通攻击、强力一击（消耗自身生命换取高伤害）、生命摄取（随机回血）
- 4 种敌人：初级战士、敏捷刺客、重装骑士、神秘法师
- 血条展示、每关结束恢复生命、每 3 胜提升属性、敌人随关卡成长
- 每关结束可选择继续下一关或结束游戏，结束后显示总胜场

## 技术栈

- Java 25（JDK 25）
- 仅使用 JDK 标准库（`Scanner`、`Random`、`ArrayList` 等），无第三方依赖
- IntelliJ IDEA 项目

## 目录结构

```text
txtgame/
├── src/
│   ├── app.java                        # 程序入口
│   ├── comtext/
│   │   └── ui/
│   │       ├── Login.java              # 注册 / 登录
│   │       └── Fightinggame.java       # 战斗主流程
│   └── comtextma/
│       └── domain/
│           ├── character.java          # 角色基类
│           ├── EnemyCharacter.java     # 敌人
│           ├── HerorCharacter.java     # 玩家角色
│           └── User.java               # 用户账号
└── .gitignore
```

## 运行

### 用 IntelliJ IDEA

打开项目，直接运行 `src/app.java` 的 `main` 方法。

### 命令行（Git Bash / macOS / Linux）

```bash
cd /path/to/txtgame
javac -d out $(find src -name "*.java")
java -cp out app
```

Windows CMD / PowerShell 中没有 `find`，可以用 IDEA 运行，或显式列出源文件：

```powershell
javac -d out src\app.java src\comtext\ui\*.java src\comtextma\domain\*.java
java -cp out app
```

## 玩法

1. 启动后输入 `1` 注册，`2` 登录，`3` 退出。
2. 注册：用户名 3–16 位，需同时包含字母和数字；密码 3–8 位，需同时包含字母和数字。
3. 登录：输入用户名、密码和随机验证码；密码输错 3 次账号会被禁用。
4. 创建角色：把 20 点分配给生命（每点 +10 HP）、攻击（每点 +2）、防御（每点 +1）。
5. 战斗：每轮选 `1` 普通攻击、`2` 强力一击（扣自己 10 HP）、`3` 生命摄取（随机回血）。
6. 每关结束输入 `y` 继续下一关，输入 `n` 结束并查看总胜场。

## 已知问题

- 登录成功后目前只打印“密码正确,游戏启动”，还没有真正进入战斗。可在 `Login.register()` 成功后调用 `new Fightinggame().fightingstart(username)`。
- 多处 `new Scanner(System.in)` 可能互相吞掉输入，建议整个程序共用一个 `Scanner` 实例。
- `Fightinggame.demage()` 的保底写的是 `damage < 0`，当攻击力恰好等于敌人防御时会造成 0 点伤害。
- 部分敌人技能名（如“猛击”“铁壁反击”）与 `enemyturn()` 里的 `case` 不匹配，抽到这些技能时敌人不会出招。
- 账号只保存在内存中，程序重启后注册信息会丢失。
