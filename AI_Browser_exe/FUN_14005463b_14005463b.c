// FUN_14005463b @ 14005463b

void FUN_14005463b(undefined8 param_1,longlong param_2)

{
  int *piVar1;
  longlong lVar2;
  int iVar3;
  
  FUN_140028aec(*(longlong *)(param_2 + 0x48));
  if ((((*(int *)(param_2 + 0x20) == 0) &&
       (piVar1 = *(int **)(param_2 + 0xf8), *piVar1 == -0x1f928c9d)) && (piVar1[6] == 4)) &&
     (((piVar1[8] == 0x19930520 || (piVar1[8] == 0x19930521)) || (piVar1[8] == 0x19930522)))) {
    iVar3 = _IsExceptionObjectToBeDestroyed(*(longlong *)(piVar1 + 10));
    if (iVar3 != 0) {
      __DestructExceptionObject(piVar1);
    }
  }
  lVar2 = FUN_1400294bc();
  *(undefined8 *)(lVar2 + 0x20) = *(undefined8 *)(param_2 + 0x30);
  lVar2 = FUN_1400294bc();
  *(undefined8 *)(lVar2 + 0x28) = *(undefined8 *)(param_2 + 0x38);
  lVar2 = FUN_1400294bc();
  *(undefined4 *)(lVar2 + 0x78) = *(undefined4 *)(param_2 + 0xe0);
  return;
}

