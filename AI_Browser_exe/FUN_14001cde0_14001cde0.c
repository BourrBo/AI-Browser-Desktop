// FUN_14001cde0 @ 14001cde0

void FUN_14001cde0(longlong param_1,undefined8 param_2)

{
  longlong *plVar1;
  
  if (*(longlong **)(param_1 + 8) != (longlong *)0x0) {
    (**(code **)(**(longlong **)(param_1 + 8) + 8))();
  }
  plVar1 = *(longlong **)(param_1 + 0x10);
  if (plVar1 != (longlong *)0x0) {
    (**(code **)(*plVar1 + 8))(plVar1,param_2);
  }
  return;
}

