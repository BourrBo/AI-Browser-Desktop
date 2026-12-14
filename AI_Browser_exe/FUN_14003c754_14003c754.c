// FUN_14003c754 @ 14003c754

bool FUN_14003c754(undefined8 param_1)

{
  int iVar1;
  ulonglong uVar2;
  bool bVar3;
  
  uVar2 = FUN_14003c794();
  bVar3 = false;
  if (uVar2 != 0) {
    iVar1 = (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1);
    bVar3 = iVar1 != 0;
  }
  return bVar3;
}

