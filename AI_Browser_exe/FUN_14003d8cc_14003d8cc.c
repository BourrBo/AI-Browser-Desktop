// FUN_14003d8cc @ 14003d8cc

undefined8 FUN_14003d8cc(undefined4 *param_1)

{
  ulong *puVar1;
  undefined8 uVar2;
  
  if (param_1 == (undefined4 *)0x0) {
    puVar1 = __doserrno();
    *puVar1 = 0x16;
    FUN_14002d030();
    uVar2 = 0x16;
  }
  else {
    *param_1 = DAT_1400746f8;
    uVar2 = 0;
  }
  return uVar2;
}

