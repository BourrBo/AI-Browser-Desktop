// FUN_140009064 @ 140009064

_Facet_base * FUN_140009064(locale *param_1)

{
  longlong lVar1;
  ulonglong uVar2;
  _Facet_base *p_Var3;
  longlong lVar4;
  __uint64 _Var5;
  _Facet_base *p_Var6;
  _Facet_base *local_res8;
  _Lockit local_res10 [8];
  _Facet_base *local_res18 [2];
  
  std::_Lockit::_Lockit(local_res10,0);
  p_Var3 = DAT_140072ce8;
  local_res18[0] = DAT_140072ce8;
  if (DAT_140072cd0 == 0) {
    std::_Lockit::_Lockit((_Lockit *)&local_res8,0);
    if (DAT_140072cd0 == 0) {
      DAT_140072ed0 = DAT_140072ed0 + 1;
      DAT_140072cd0 = (ulonglong)DAT_140072ed0;
    }
    std::_Lockit::~_Lockit((_Lockit *)&local_res8);
  }
  uVar2 = DAT_140072cd0;
  lVar4 = *(longlong *)(param_1 + 8);
  lVar1 = DAT_140072cd0 * 8;
  if (DAT_140072cd0 < *(ulonglong *)(lVar4 + 0x18)) {
    p_Var6 = *(_Facet_base **)(lVar1 + *(longlong *)(lVar4 + 0x10));
    if (p_Var6 != (_Facet_base *)0x0) goto LAB_140009154;
  }
  else {
    p_Var6 = (_Facet_base *)0x0;
  }
  if (*(char *)(lVar4 + 0x24) == '\0') {
LAB_140009110:
    if (p_Var6 != (_Facet_base *)0x0) goto LAB_140009154;
  }
  else {
    lVar4 = FUN_140025068();
    if (uVar2 < *(ulonglong *)(lVar4 + 0x18)) {
      p_Var6 = *(_Facet_base **)(lVar1 + *(longlong *)(lVar4 + 0x10));
      goto LAB_140009110;
    }
  }
  p_Var6 = p_Var3;
  if (p_Var3 == (_Facet_base *)0x0) {
    _Var5 = std::codecvt<char,char,_Mbstatet>::_Getcat((facet **)local_res18,param_1);
    p_Var6 = local_res18[0];
    if (_Var5 == 0xffffffffffffffff) {
                    /* WARNING: Subroutine does not return */
      FUN_140004be4();
    }
    local_res8 = local_res18[0];
    std::_Facet_Register(local_res18[0]);
    (**(code **)(*(longlong *)p_Var6 + 8))(p_Var6);
    DAT_140072ce8 = p_Var6;
  }
LAB_140009154:
  std::_Lockit::~_Lockit(local_res10);
  return p_Var6;
}

