// FUN_14000ae94 @ 14000ae94

undefined8 FUN_14000ae94(longlong *param_1,longlong param_2)

{
  longlong lVar1;
  undefined8 uVar2;
  undefined8 *puVar3;
  UINT *pUVar4;
  char *pcVar5;
  bool bVar6;
  UINT local_98 [8];
  _Locinfo local_78 [112];
  
  bVar6 = false;
  if ((param_1 != (longlong *)0x0) && (*param_1 == 0)) {
    puVar3 = (undefined8 *)FUN_140026798(0x30);
    if (puVar3 == (undefined8 *)0x0) {
      puVar3 = (undefined8 *)0x0;
    }
    else {
      lVar1 = *(longlong *)(param_2 + 8);
      if (lVar1 == 0) {
        pcVar5 = "";
      }
      else {
        pcVar5 = *(char **)(lVar1 + 0x28);
        if (pcVar5 == (char *)0x0) {
          pcVar5 = (char *)(lVar1 + 0x30);
        }
      }
      std::_Locinfo::_Locinfo(local_78,pcVar5);
      bVar6 = true;
      *(undefined4 *)(puVar3 + 1) = 0;
      *puVar3 = std::ctype<char>::vftable;
      pUVar4 = FUN_14002533c(local_98);
      uVar2 = *(undefined8 *)(pUVar4 + 2);
      puVar3[2] = *(undefined8 *)pUVar4;
      puVar3[3] = uVar2;
      uVar2 = *(undefined8 *)(pUVar4 + 6);
      puVar3[4] = *(undefined8 *)(pUVar4 + 4);
      puVar3[5] = uVar2;
    }
    *param_1 = (longlong)puVar3;
    if (bVar6) {
      std::_Locinfo::~_Locinfo(local_78);
    }
  }
  return 2;
}

