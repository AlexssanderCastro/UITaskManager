# 🔔 Lembretes — To-Do & Reminders App

A simple Android **To-Do / reminders** app built with **Kotlin** and **Jetpack Compose**.
It lets the user register everyday activities (study, drinking water, exercise,
medication, personal appointments) and receive **local notifications** at the
scheduled time — even when the app is closed. It also supports **Light/Dark theme**
toggle (persisted) with a clean **blue & white** visual identity.

> 🇺🇸 **English** version below · 🇧🇷 Versão em **Português** mais abaixo
> ([ir para o português](#-português)).

---

## 🇺🇸 English

### 📌 Description
A mobile reminders app where each task has at least a **title** and a **scheduled
time**. At that time the app fires a **local notification** showing the task name
and a custom reminder message. The user can organize tasks into **categories**
("Drink Water", "Study", "Medication", or any custom one).

### ✨ Features
- **Create tasks** with title, category (suggestions or free text), custom reminder
  message and scheduled date/time.
- **Local notifications** scheduled with `AlarmManager` that fire **even when the
  app is closed**, showing the task name and the custom message.
- **Automatic rescheduling after device reboot** (`BootReceiver`).
- **Light / Dark theme** toggle in the top bar, with the choice **persisted**
  across sessions; the whole UI follows the change.
- **Enable/disable** a reminder (re-schedules or cancels the alarm) and **delete**
  tasks.
- **Local database persistence** with **Room (SQLite)** and reactive reads via `Flow`.

### 🛠️ Technologies
- Kotlin + Coroutines / Flow
- Jetpack Compose + Material 3
- Room (local database over SQLite) + KSP
- AndroidX (Activity Compose, Lifecycle ViewModel Compose)
- AlarmManager + BroadcastReceiver
- SharedPreferences (theme preference)

### 🧱 Project structure
```
app/src/main/java/com/example/uitaskmanager/
├── MainActivity.kt                 # Entry point: applies theme + asks notification permission
├── data/
│   ├── Task.kt                     # Room @Entity
│   ├── TaskDao.kt                  # Room DAO (queries/insert/delete)
│   ├── AppDatabase.kt              # RoomDatabase
│   ├── TaskRepository.kt           # Repository (ViewModel <-> Room)
│   ├── ThemePreferences.kt         # Theme preference persistence
│   └── Categories.kt               # Suggested categories + emojis
├── notification/
│   ├── ReminderScheduler.kt        # Schedules/cancels alarms (AlarmManager)
│   ├── ReminderReceiver.kt         # Receives the alarm and shows the notification
│   ├── NotificationHelper.kt       # Notification channel + builder
│   └── BootReceiver.kt             # Reschedules reminders after reboot
└── ui/
    ├── TaskViewModel.kt            # UI state (tasks + theme) and business rules
    ├── TaskListScreen.kt           # Main screen (orchestrates the components)
    ├── AddTaskDialog.kt            # Task creation form
    ├── components/                 # Reusable UI components
    │   ├── TasksTopBar.kt          #   top bar + theme toggle
    │   ├── TaskItem.kt             #   single task card
    │   ├── EmptyState.kt           #   empty list state
    │   └── CategorySelector.kt     #   category chips + field
    └── theme/                      # Color.kt, Theme.kt, Type.kt (blue/white palette)
```

**Architecture:** layered (data / notification / ui) following **MVVM**, with the
**Repository pattern**, **Singletons** for the database/preferences, and a
**unidirectional data flow** (state down, events up) in Compose.

### ▶️ How to run
**Requirements:** Android Studio (recent), JDK 11+, an emulator or physical device
with **Android 7.0 (API 24)+**.

1. Clone the repository:
   ```bash
   git clone https://github.com/<user>/<repo>.git
   ```
2. Open the project folder in **Android Studio** (`File > Open`).
3. Wait for the **Gradle Sync** (it may download SDK Platform 37 the first time).
4. Pick a device/emulator and click **Run ▶** (`Shift + F10`).

Build from the command line (optional):
```bash
./gradlew assembleDebug
```
The APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

> 💡 **Tip to test notifications:** when creating a task, pick a time 1–2 minutes
> ahead and grant the notification permission on first launch. On some devices
> (Xiaomi/Huawei) you may need to allow "Alarms & reminders" and auto-start.

---

## 🇧🇷 Português

### 📌 Descrição
Aplicativo móvel de lembretes em que cada tarefa possui, no mínimo, um **título**
e um **horário programado**. Nesse horário, o app dispara uma **notificação local**
exibindo o nome da tarefa e uma mensagem personalizada. O usuário pode organizar
as tarefas em **categorias** ("Beber Água", "Estudar", "Medicamento" ou qualquer
outra que desejar).

### ✨ Funcionalidades
- **Cadastro de tarefas** com título, categoria (sugestões ou texto livre),
  mensagem personalizada e data/horário programados.
- **Notificações locais** agendadas com `AlarmManager` que disparam **mesmo com o
  app fechado**, exibindo o nome da tarefa e a mensagem personalizada.
- **Reagendamento automático após reiniciar o aparelho** (`BootReceiver`).
- **Tema Claro / Escuro** com interruptor na barra superior e estado **persistido**
  entre sessões; toda a interface acompanha a mudança.
- **Ativar/desativar** o lembrete (reagenda ou cancela o alarme) e **excluir**
  tarefas.
- **Persistência local** com banco de dados **Room (SQLite)** e leitura reativa
  via `Flow`.

### 🛠️ Tecnologias
- Kotlin + Coroutines / Flow
- Jetpack Compose + Material 3
- Room (banco de dados local sobre SQLite) + KSP
- AndroidX (Activity Compose, Lifecycle ViewModel Compose)
- AlarmManager + BroadcastReceiver
- SharedPreferences (preferência de tema)

### 🧱 Estrutura do projeto
```
app/src/main/java/com/example/uitaskmanager/
├── MainActivity.kt                 # Entrada: aplica o tema + pede permissão de notificação
├── data/
│   ├── Task.kt                     # Entidade Room (@Entity)
│   ├── TaskDao.kt                  # DAO do Room (consultas/inserções/exclusões)
│   ├── AppDatabase.kt              # Banco Room (RoomDatabase)
│   ├── TaskRepository.kt           # Repositório (ViewModel <-> Room)
│   ├── ThemePreferences.kt         # Persistência da preferência de tema
│   └── Categories.kt               # Categorias sugeridas + emojis
├── notification/
│   ├── ReminderScheduler.kt        # Agenda/cancela alarmes (AlarmManager)
│   ├── ReminderReceiver.kt         # Recebe o alarme e mostra a notificação
│   ├── NotificationHelper.kt       # Canal de notificação + montagem
│   └── BootReceiver.kt             # Reagenda lembretes após o boot
└── ui/
    ├── TaskViewModel.kt            # Estado da UI (tarefas + tema) e regras de negócio
    ├── TaskListScreen.kt           # Tela principal (orquestra os componentes)
    ├── AddTaskDialog.kt            # Formulário de cadastro de tarefa
    ├── components/                 # Componentes reutilizáveis da interface
    │   ├── TasksTopBar.kt          #   barra superior + alternância de tema
    │   ├── TaskItem.kt             #   card de uma tarefa
    │   ├── EmptyState.kt           #   estado de lista vazia
    │   └── CategorySelector.kt     #   chips + campo de categoria
    └── theme/                      # Color.kt, Theme.kt, Type.kt (paleta azul/branco)
```

**Arquitetura:** em camadas (data / notification / ui) seguindo **MVVM**, com
**Repository pattern**, **Singletons** para banco/preferências e **fluxo
unidirecional de dados** (state down, events up) no Compose.

### 🔐 Permissões (AndroidManifest)
| Permissão | Para quê |
|-----------|----------|
| `POST_NOTIFICATIONS` | Exibir notificações no Android 13+ (pedida em execução) |
| `SCHEDULE_EXACT_ALARM` / `USE_EXACT_ALARM` | Agendar alarmes no horário exato |
| `RECEIVE_BOOT_COMPLETED` | Reagendar lembretes após reiniciar o aparelho |
| `VIBRATE` | Vibração da notificação |

### ▶️ Como executar
**Pré-requisitos:** Android Studio (recente), JDK 11+, um emulador ou dispositivo
físico com **Android 7.0 (API 24) ou superior**.

1. Clone o repositório:
   ```bash
   git clone https://github.com/<usuario>/<repositorio>.git
   ```
2. Abra a pasta do projeto no **Android Studio** (`File > Open`).
3. Aguarde o **Gradle Sync** (na primeira vez pode baixar o SDK Platform 37).
4. Selecione um dispositivo/emulador e clique em **Run ▶** (`Shift + F10`).

Compilando pela linha de comando (opcional):
```bash
./gradlew assembleDebug
```
O APK fica em `app/build/outputs/apk/debug/app-debug.apk`.

> 💡 **Dica para testar a notificação:** ao cadastrar, escolha um horário 1–2 min
> à frente e conceda a permissão de notificação na primeira execução. Em alguns
> aparelhos (Xiaomi/Huawei) pode ser necessário permitir "Alarmes e lembretes" e
> a inicialização automática do app.

---

## 🎬 Demo video / Vídeo de demonstração
> 📺 **YouTube (unlisted / não listado):** _add the link here / adicione o link aqui_
> — demonstrating task creation, notifications and the light/dark theme toggle.
