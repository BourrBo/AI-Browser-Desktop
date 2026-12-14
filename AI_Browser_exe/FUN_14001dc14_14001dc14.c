// FUN_14001dc14 @ 14001dc14

void FUN_14001dc14(undefined8 *param_1)

{
  longlong *plVar1;
  undefined8 *puVar2;
  
  plVar1 = (longlong *)*param_1;
  if (plVar1 != (longlong *)0x0) {
    puVar2 = (undefined8 *)plVar1[1];
    if (puVar2 != (undefined8 *)0x0) {
      (**(code **)*puVar2)(puVar2,1);
    }
    puVar2 = (undefined8 *)*plVar1;
    if (puVar2 != (undefined8 *)0x0) {
      (**(code **)*puVar2)(puVar2,1);
    }
    thunk_FUN_14002d0c8(plVar1);
  }
  return;
}

