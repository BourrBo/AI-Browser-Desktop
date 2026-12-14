// FUN_140009174 @ 140009174

_Facet_base * FUN_140009174(longlong param_1)

{
  _Facet_base *p_Var1;
  ulonglong uVar2;
  longlong lVar3;
  longlong lVar4;
  _Facet_base *p_Var5;
  _Facet_base *local_res8;
  _Lockit local_res10 [8];
  _Facet_base *local_res18 [2];
  
  std::_Lockit::_Lockit(local_res10,0);
  p_Var1 = DAT_140072ce0;
  local_res18[0] = DAT_140072ce0;
  if (DAT_140072ee8 == 0) {
    std::_Lockit::_Lockit((_Lockit *)&local_res8,0);
    if (DAT_140072ee8 == 0) {
      DAT_140072ed0 = DAT_140072ed0 + 1;
      DAT_140072ee8 = (ulonglong)DAT_140072ed0;
    }
    std::_Lockit::~_Lockit((_Lockit *)&local_res8);
  }
  uVar2 = DAT_140072ee8;
  lVar3 = *(longlong *)(param_1 + 8);
  lVar4 = DAT_140072ee8 * 8;
  if (DAT_140072ee8 < *(ulonglong *)(lVar3 + 0x18)) {
    p_Var5 = *(_Facet_base **)(lVar4 + *(longlong *)(lVar3 + 0x10));
    if (p_Var5 != (_Facet_base *)0x0) goto LAB_140009264;
  }
  else {
    p_Var5 = (_Facet_base *)0x0;
  }
  if (*(char *)(lVar3 + 0x24) == '\0') {
LAB_140009220:
    if (p_Var5 != (_Facet_base *)0x0) goto LAB_140009264;
  }
  else {
    lVar3 = FUN_140025068();
    if (uVar2 < *(ulonglong *)(lVar3 + 0x18)) {
      p_Var5 = *(_Facet_base **)(lVar4 + *(longlong *)(lVar3 + 0x10));
      goto LAB_140009220;
    }
  }
  p_Var5 = p_Var1;
  if (p_Var1 == (_Facet_base *)0x0) {
    lVar4 = FUN_14000ae94((longlong *)local_res18,param_1);
    p_Var5 = local_res18[0];
    if (lVar4 == -1) {
                    /* WARNING: Subroutine does not return */
      FUN_140004be4();
    }
    local_res8 = local_res18[0];
    std::_Facet_Register(local_res18[0]);
    (**(code **)(*(longlong *)p_Var5 + 8))(p_Var5);
    DAT_140072ce0 = p_Var5;
  }
LAB_140009264:
  std::_Lockit::~_Lockit(local_res10);
  return p_Var5;
}

