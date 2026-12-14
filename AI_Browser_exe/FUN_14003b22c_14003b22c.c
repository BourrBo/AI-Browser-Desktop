// FUN_14003b22c @ 14003b22c

undefined1 (*) [32] FUN_14003b22c(undefined8 *param_1)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  ulonglong uVar3;
  undefined1 (*pauVar4) [32];
  ulong *puVar5;
  
  pauVar4 = (undefined1 (*) [32])param_1[2];
  if ((pauVar4 == (undefined1 (*) [32])0x0) || (param_1[4] == 0)) {
    return (undefined1 (*) [32])0x0;
  }
  if (*(char *)(param_1 + 5) != '\0') goto LAB_14003b2d7;
  pauVar4 = _malloc_base(param_1[4] * 2);
  uVar1 = param_1[3];
  puVar2 = (undefined8 *)param_1[2];
  uVar3 = param_1[4];
  if (uVar1 == 0) goto LAB_14003b2d7;
  if (pauVar4 == (undefined1 (*) [32])0x0) {
LAB_14003b289:
    puVar5 = __doserrno();
    *puVar5 = 0x16;
  }
  else {
    if ((puVar2 != (undefined8 *)0x0) && (uVar1 <= uVar3)) {
      FUN_140027850((undefined8 *)pauVar4,puVar2,uVar1);
      goto LAB_14003b2d7;
    }
    FUN_140028d10(pauVar4,0,uVar3);
    if (puVar2 == (undefined8 *)0x0) goto LAB_14003b289;
    if (uVar1 <= uVar3) goto LAB_14003b2d7;
    puVar5 = __doserrno();
    *puVar5 = 0x22;
  }
  FUN_14002d030();
LAB_14003b2d7:
  param_1[4] = 0;
  param_1[2] = *param_1;
  param_1[3] = param_1[1];
  return pauVar4;
}

