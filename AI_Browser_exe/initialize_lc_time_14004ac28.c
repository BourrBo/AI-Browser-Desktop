// initialize_lc_time @ 14004ac28

/* Library Function - Single Match
    bool __cdecl initialize_lc_time(struct __crt_lc_time_data * __ptr64 const,struct
   __crt_locale_data * __ptr64 const)
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

bool __cdecl initialize_lc_time(__crt_lc_time_data *param_1,__crt_locale_data *param_2)

{
  undefined1 (*pauVar1) [32];
  short *psVar2;
  LPWSTR pWVar3;
  LPWSTR pWVar4;
  LPWSTR pWVar5;
  LPWSTR pWVar6;
  LPWSTR pWVar7;
  LPWSTR pWVar8;
  LPWSTR pWVar9;
  LPWSTR pWVar10;
  LPWSTR pWVar11;
  LPWSTR pWVar12;
  LPWSTR pWVar13;
  uint uVar14;
  __crt_lc_time_data *p_Var15;
  longlong lVar16;
  LCTYPE LVar17;
  __crt_locale_data *local_38;
  undefined8 local_30;
  
  pauVar1 = *(undefined1 (**) [32])(param_2 + 0x150);
  uVar14 = 0;
  local_30 = 0;
  local_38 = param_2;
  psVar2 = FUN_14003dd00(pauVar1);
  *(short **)(param_1 + 0x2b8) = psVar2;
  LVar17 = 0x31;
  lVar16 = 7;
  do {
    p_Var15 = param_1 + (ulonglong)((LVar17 - 0x30) % 7) * 8;
    pWVar3 = FUN_140047a50((__crt_locale_pointers *)&local_38,1,(ushort *)pauVar1,LVar17,
                           (longlong *)p_Var15);
    pWVar4 = FUN_140047a50((__crt_locale_pointers *)&local_38,1,(ushort *)pauVar1,LVar17 - 7,
                           (longlong *)(p_Var15 + 0x38));
    pWVar5 = FUN_140047a50((__crt_locale_pointers *)&local_38,2,(ushort *)pauVar1,LVar17,
                           (longlong *)(p_Var15 + 0x160));
    pWVar6 = FUN_140047a50((__crt_locale_pointers *)&local_38,2,(ushort *)pauVar1,LVar17 - 7,
                           (longlong *)(p_Var15 + 0x198));
    uVar14 = uVar14 | (uint)pWVar3 | (uint)pWVar4 | (uint)pWVar5 | (uint)pWVar6;
    LVar17 = LVar17 + 1;
    lVar16 = lVar16 + -1;
  } while (lVar16 != 0);
  LVar17 = 0x38;
  lVar16 = 0xc;
  p_Var15 = param_1 + 0xd0;
  do {
    pWVar3 = FUN_140047a50((__crt_locale_pointers *)&local_38,1,(ushort *)pauVar1,LVar17 + 0xc,
                           (longlong *)(p_Var15 + -0x60));
    pWVar4 = FUN_140047a50((__crt_locale_pointers *)&local_38,1,(ushort *)pauVar1,LVar17,
                           (longlong *)p_Var15);
    pWVar5 = FUN_140047a50((__crt_locale_pointers *)&local_38,2,(ushort *)pauVar1,LVar17 + 0xc,
                           (longlong *)(p_Var15 + 0x100));
    pWVar6 = FUN_140047a50((__crt_locale_pointers *)&local_38,2,(ushort *)pauVar1,LVar17,
                           (longlong *)(p_Var15 + 0x160));
    uVar14 = uVar14 | (uint)pWVar3 | (uint)pWVar4 | (uint)pWVar5 | (uint)pWVar6;
    p_Var15 = p_Var15 + 8;
    LVar17 = LVar17 + 1;
    lVar16 = lVar16 + -1;
  } while (lVar16 != 0);
  pWVar3 = FUN_140047a50((__crt_locale_pointers *)&local_38,1,(ushort *)pauVar1,0x28,
                         (longlong *)(param_1 + 0x130));
  pWVar4 = FUN_140047a50((__crt_locale_pointers *)&local_38,1,(ushort *)pauVar1,0x29,
                         (longlong *)(param_1 + 0x138));
  pWVar5 = FUN_140047a50((__crt_locale_pointers *)&local_38,2,(ushort *)pauVar1,0x28,
                         (longlong *)(param_1 + 0x290));
  pWVar6 = FUN_140047a50((__crt_locale_pointers *)&local_38,2,(ushort *)pauVar1,0x29,
                         (longlong *)(param_1 + 0x298));
  pWVar7 = FUN_140047a50((__crt_locale_pointers *)&local_38,1,(ushort *)pauVar1,0x1f,
                         (longlong *)(param_1 + 0x140));
  pWVar8 = FUN_140047a50((__crt_locale_pointers *)&local_38,1,(ushort *)pauVar1,0x20,
                         (longlong *)(param_1 + 0x148));
  pWVar9 = FUN_140047a50((__crt_locale_pointers *)&local_38,1,(ushort *)pauVar1,0x1003,
                         (longlong *)(param_1 + 0x150));
  pWVar10 = FUN_140047a50((__crt_locale_pointers *)&local_38,0,(ushort *)pauVar1,0x1009,
                          (longlong *)(param_1 + 0x158));
  pWVar11 = FUN_140047a50((__crt_locale_pointers *)&local_38,2,(ushort *)pauVar1,0x1f,
                          (longlong *)(param_1 + 0x2a0));
  pWVar12 = FUN_140047a50((__crt_locale_pointers *)&local_38,2,(ushort *)pauVar1,0x20,
                          (longlong *)(param_1 + 0x2a8));
  pWVar13 = FUN_140047a50((__crt_locale_pointers *)&local_38,2,(ushort *)pauVar1,0x1003,
                          (longlong *)(param_1 + 0x2b0));
  return (int)pWVar13 == 0 &&
         ((((((((((uVar14 == 0 && (int)pWVar3 == 0) && (int)pWVar4 == 0) && (int)pWVar5 == 0) &&
               (int)pWVar6 == 0) && (int)pWVar7 == 0) && (int)pWVar8 == 0) && (int)pWVar9 == 0) &&
           (int)pWVar10 == 0) && (int)pWVar11 == 0) && (int)pWVar12 == 0);
}

