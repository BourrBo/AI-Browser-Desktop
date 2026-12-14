// FUN_14001ed74 @ 14001ed74

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

HMODULE FUN_14001ed74(HMODULE param_1,byte *param_2,char *param_3,LPCWSTR param_4,DWORD param_5)

{
  LPVOID pvVar1;
  bool bVar2;
  longlong *plVar3;
  int *piVar4;
  undefined *puVar5;
  longlong *plVar6;
  LPVOID pvVar7;
  char *pcVar8;
  undefined1 auStackY_288 [32];
  HMODULE local_258 [2];
  longlong local_248 [17];
  undefined **local_1c0 [13];
  longlong local_158;
  undefined1 local_150 [128];
  undefined **local_d0 [13];
  byte local_68;
  undefined7 uStack_67;
  undefined8 local_58;
  ulonglong uStack_50;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_288;
  local_258[0] = param_1;
  FUN_140013858(&local_158,1);
  pcVar8 = "Some error";
  if (param_3 != (char *)0x0) {
    pcVar8 = param_3;
  }
  plVar3 = FUN_140012e50(&local_158,pcVar8);
  plVar3 = FUN_140012e50(plVar3," [");
  plVar3 = FUN_14001e918(plVar3,param_5);
  FUN_140012e50(plVar3,"]");
  local_258[0] = (HMODULE)0x0;
  if (param_4 != (LPCWSTR)0x0) {
    GetModuleHandleExW(6,param_4,local_258);
    if (local_258[0] == (HMODULE)0x0) {
      piVar4 = (int *)FUN_14001c8bc();
      bVar2 = FUN_14001c930(piVar4,2);
      if (bVar2) {
        FUN_140002e14(local_248,1);
        FUN_1400012f0(local_248,"GetModuleHandleEx() failed for ");
        FUN_140019e84(local_248,param_4);
        FUN_1400012f0(local_248," address.");
        puVar5 = FUN_14001c8bc();
        FUN_140006fb4((longlong)puVar5,2,
                      (undefined1 (*) [32])
                      L"s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinErrorHandling.cpp",
                      0x2f,(undefined1 (*) [32])L"`anonymous-namespace\'::makeMessage",
                      (longlong)local_248);
        FUN_140003a14((longlong)local_1c0);
        local_1c0[0] = std::ios_base::vftable;
        std::ios_base::_Ios_base_dtor((ios_base *)local_1c0);
      }
      if (local_258[0] == (HMODULE)0x0) goto LAB_14001ef7e;
    }
  }
  plVar6 = FUN_14001ead4((longlong *)&local_68,param_5,local_258[0]);
  FUN_140002e14(local_248,1);
  plVar3 = plVar6;
  if (7 < (ulonglong)plVar6[3]) {
    plVar3 = (longlong *)*plVar6;
  }
  FUN_14000230c(local_248,plVar3,plVar6[2]);
  plVar3 = FUN_140012e50(&local_158,"(");
  plVar3 = FUN_140013bfc(plVar3,(longlong)local_248);
  FUN_140012e50(plVar3,")");
  FUN_140003a14((longlong)local_1c0);
  local_1c0[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_1c0);
  FID_conflict__Tidy_deallocate((longlong *)&local_68);
LAB_14001ef7e:
  FUN_1400168b4((longlong)local_150,(longlong *)&local_68);
  FUN_1400159a8((undefined8 *)param_1,param_2,&local_68);
  if (0xf < uStack_50) {
    pvVar1 = (LPVOID)CONCAT71(uStack_67,local_68);
    pvVar7 = pvVar1;
    if ((0xfff < uStack_50 + 1) &&
       (pvVar7 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar7)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar7);
  }
  local_58 = _DAT_140056300;
  uStack_50 = _UNK_140056308;
  local_68 = 0;
  FUN_14001396c((longlong)local_d0);
  local_d0[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_d0);
  return param_1;
}

