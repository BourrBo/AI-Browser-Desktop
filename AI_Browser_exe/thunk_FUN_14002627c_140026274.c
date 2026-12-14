// thunk_FUN_14002627c @ 140026274

_iobuf * thunk_FUN_14002627c(wchar_t *param_1,uint param_2,int param_3)

{
  uint uVar1;
  int iVar2;
  uint *puVar3;
  _iobuf *p_Var4;
  uint uVar5;
  uint uVar7;
  _iobuf *p_Var8;
  _iobuf *p_Var6;
  
  p_Var8 = (_iobuf *)0x0;
  uVar5 = 0;
  uVar1 = param_2 | 1;
  if ((param_2 & 0x40) == 0) {
    uVar1 = param_2;
  }
  uVar7 = uVar1 | 2;
  if ((uVar1 & 8) == 0) {
    uVar7 = uVar1;
  }
  if (DAT_1400712e0 != (uVar7 & 0xffffffbb)) {
    puVar3 = &DAT_1400712e0;
    p_Var6 = p_Var8;
    do {
      uVar5 = (int)p_Var6 + 1;
      p_Var6 = (_iobuf *)(ulonglong)uVar5;
      puVar3 = puVar3 + 1;
      if (puVar3 == (uint *)&DAT_140071330) {
        return (_iobuf *)0x0;
      }
    } while (*puVar3 != (uVar7 & 0xffffffbb));
  }
  p_Var4 = common_fsopen<wchar_t>(param_1,(wchar_t *)(&PTR_DAT_140059300)[(int)uVar5],param_3);
  p_Var6 = p_Var8;
  if (((p_Var4 != (_iobuf *)0x0) && (p_Var6 = p_Var4, (param_2 & 4) != 0)) &&
     (iVar2 = FUN_140034a64(p_Var4,0,2), iVar2 != 0)) {
    FUN_140033bb8(p_Var4);
    p_Var6 = p_Var8;
  }
  return p_Var6;
}

