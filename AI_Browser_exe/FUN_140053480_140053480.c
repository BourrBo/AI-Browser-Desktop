// FUN_140053480 @ 140053480

undefined8 FUN_140053480(undefined8 param_1,longlong param_2)

{
  *(char **)(param_2 + 0x48) = "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinApp.cpp";
  *(char **)(param_2 + 0x50) = "app::wlaunch";
  *(undefined4 *)(param_2 + 0x58) = 0x83;
  FUN_140016454((undefined8 *)(param_2 + 0x48),*(longlong **)(param_2 + 0x28));
  return 0;
}

