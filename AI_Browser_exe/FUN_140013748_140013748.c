// FUN_140013748 @ 140013748

_Facet_base * FUN_140013748(longlong param_1)

{
  ulonglong uVar1;
  _Facet_base *p_Var2;
  longlong lVar3;
  longlong lVar4;
  _Facet_base *p_Var5;
  _Facet_base *local_res8;
  _Lockit local_res10 [8];
  _Facet_base *local_res18 [2];
  
  std::_Lockit::_Lockit(local_res10,0);
  p_Var2 = DAT_140072d38;
  local_res18[0] = DAT_140072d38;
  if (DAT_140072d28 == 0) {
    std::_Lockit::_Lockit((_Lockit *)&local_res8,0);
    if (DAT_140072d28 == 0) {
      DAT_140072ed0 = DAT_140072ed0 + 1;
      DAT_140072d28 = (ulonglong)DAT_140072ed0;
    }
    std::_Lockit::~_Lockit((_Lockit *)&local_res8);
  }
  uVar1 = DAT_140072d28;
  lVar3 = *(longlong *)(param_1 + 8);
  lVar4 = DAT_140072d28 * 8;
  if (DAT_140072d28 < *(ulonglong *)(lVar3 + 0x18)) {
    p_Var5 = *(_Facet_base **)(lVar4 + *(longlong *)(lVar3 + 0x10));
    if (p_Var5 != (_Facet_base *)0x0) goto LAB_140013838;
  }
  else {
    p_Var5 = (_Facet_base *)0x0;
  }
  if (*(char *)(lVar3 + 0x24) == '\0') {
LAB_1400137f4:
    if (p_Var5 != (_Facet_base *)0x0) goto LAB_140013838;
  }
  else {
    lVar3 = FUN_140025068();
    if (uVar1 < *(ulonglong *)(lVar3 + 0x18)) {
      p_Var5 = *(_Facet_base **)(lVar4 + *(longlong *)(lVar3 + 0x10));
      goto LAB_1400137f4;
    }
  }
  p_Var5 = p_Var2;
  if (p_Var2 == (_Facet_base *)0x0) {
    lVar4 = Getcat((longlong *)local_res18,param_1);
    p_Var5 = local_res18[0];
    if (lVar4 == -1) {
                    /* WARNING: Subroutine does not return */
      FUN_140004be4();
    }
    local_res8 = local_res18[0];
    std::_Facet_Register(local_res18[0]);
    (**(code **)(*(longlong *)p_Var5 + 8))(p_Var5);
    DAT_140072d38 = p_Var5;
  }
LAB_140013838:
  std::_Lockit::~_Lockit(local_res10);
  return p_Var5;
}

