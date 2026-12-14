// FUN_140004660 @ 140004660

undefined8 FUN_140004660(longlong *param_1,longlong param_2)

{
  longlong lVar1;
  undefined8 uVar2;
  undefined8 *puVar3;
  UINT *pUVar4;
  _Cvtvec *p_Var5;
  char *pcVar6;
  bool bVar7;
  UINT local_c8 [8];
  _Cvtvec local_a8;
  _Locinfo local_78 [112];
  
  bVar7 = false;
  if ((param_1 != (longlong *)0x0) && (*param_1 == 0)) {
    puVar3 = (undefined8 *)FUN_140026798(0x60);
    if (puVar3 == (undefined8 *)0x0) {
      puVar3 = (undefined8 *)0x0;
    }
    else {
      lVar1 = *(longlong *)(param_2 + 8);
      if (lVar1 == 0) {
        pcVar6 = "";
      }
      else {
        pcVar6 = *(char **)(lVar1 + 0x28);
        if (pcVar6 == (char *)0x0) {
          pcVar6 = (char *)(lVar1 + 0x30);
        }
      }
      std::_Locinfo::_Locinfo(local_78,pcVar6);
      bVar7 = true;
      *(undefined4 *)(puVar3 + 1) = 0;
      *puVar3 = std::ctype<unsigned_short>::vftable;
      pUVar4 = FUN_14002533c(local_c8);
      uVar2 = *(undefined8 *)(pUVar4 + 2);
      puVar3[2] = *(undefined8 *)pUVar4;
      puVar3[3] = uVar2;
      uVar2 = *(undefined8 *)(pUVar4 + 6);
      puVar3[4] = *(undefined8 *)(pUVar4 + 4);
      puVar3[5] = uVar2;
      p_Var5 = _Getcvt(&local_a8);
      uVar2 = *(undefined8 *)&p_Var5->_Isclocale;
      puVar3[6] = *(undefined8 *)p_Var5;
      puVar3[7] = uVar2;
      uVar2 = *(undefined8 *)(p_Var5->_Isleadbyte + 0xc);
      puVar3[8] = *(undefined8 *)(p_Var5->_Isleadbyte + 4);
      puVar3[9] = uVar2;
      puVar3[10] = *(undefined8 *)(p_Var5->_Isleadbyte + 0x14);
      *(undefined4 *)(puVar3 + 0xb) = *(undefined4 *)(p_Var5->_Isleadbyte + 0x1c);
    }
    *param_1 = (longlong)puVar3;
    if (bVar7) {
      std::_Locinfo::~_Locinfo(local_78);
    }
  }
  return 2;
}

