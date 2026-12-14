// FUN_14001dadc @ 14001dadc

longlong * FUN_14001dadc(longlong *param_1)

{
  longlong *plVar1;
  BOOL BVar2;
  undefined8 *puVar3;
  FILE *pFVar4;
  undefined8 *puVar5;
  longlong local_28;
  longlong local_20;
  
  *param_1 = 0;
  plVar1 = param_1 + 1;
  *plVar1 = 0;
  BVar2 = AttachConsole(0xffffffff);
  if ((BVar2 == 0) && (BVar2 = AllocConsole(), BVar2 == 0)) {
    return param_1;
  }
  puVar3 = (undefined8 *)FUN_140026798(0x18);
  puVar5 = (undefined8 *)0x0;
  if (puVar3 != (undefined8 *)0x0) {
    pFVar4 = (FILE *)FUN_14003392c(1);
    puVar5 = FUN_14001da08(puVar3,pFVar4);
  }
  if (param_1 == &local_28) {
    if (puVar5 != (undefined8 *)0x0) {
      (**(code **)*puVar5)(puVar5,1);
    }
  }
  else {
    puVar3 = (undefined8 *)*param_1;
    *param_1 = (longlong)puVar5;
    if (puVar3 != (undefined8 *)0x0) {
      (**(code **)*puVar3)(puVar3,1);
    }
  }
  puVar3 = (undefined8 *)FUN_140026798(0x18);
  puVar5 = (undefined8 *)0x0;
  if (puVar3 != (undefined8 *)0x0) {
    pFVar4 = (FILE *)FUN_14003392c(2);
    puVar5 = FUN_14001da08(puVar3,pFVar4);
  }
  if (plVar1 == &local_20) {
    if (puVar5 != (undefined8 *)0x0) {
      (**(code **)*puVar5)(puVar5,1);
    }
  }
  else {
    puVar3 = (undefined8 *)*plVar1;
    *plVar1 = (longlong)puVar5;
    if (puVar3 != (undefined8 *)0x0) {
      (**(code **)*puVar3)(puVar3,1);
    }
  }
  return param_1;
}

