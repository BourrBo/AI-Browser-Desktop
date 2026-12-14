// FUN_14003d788 @ 14003d788

undefined8 FUN_14003d788(undefined8 param_1)

{
  undefined8 uVar1;
  byte bVar2;
  
  bVar2 = (byte)DAT_140071348 & 0x3f;
  if ((DAT_140073f98 ^ DAT_140071348) >> bVar2 == 0 &&
      (DAT_140073f98 ^ DAT_140071348) << 0x40 - bVar2 == 0) {
    return 0;
  }
  uVar1 = (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1);
  return uVar1;
}

