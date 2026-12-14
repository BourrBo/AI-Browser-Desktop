// FUN_14001d074 @ 14001d074

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 * FUN_14001d074(undefined8 *param_1,short *param_2)

{
  bool bVar1;
  ulonglong uVar2;
  longlong *plVar3;
  longlong *plVar4;
  int *piVar5;
  undefined *puVar6;
  basic_istream<char,std::char_traits<char>_> *pbVar7;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar8;
  undefined8 *puVar9;
  LPVOID pvVar10;
  wchar_t ****ppppwVar11;
  undefined8 ****ppppuVar12;
  undefined1 auStackY_368 [32];
  undefined8 *local_330;
  ulonglong local_328;
  undefined8 *local_318;
  longlong local_310 [17];
  undefined **local_288 [11];
  int iStack_22c;
  longlong local_228 [2];
  int aiStack_218 [40];
  undefined **local_178 [12];
  wchar_t ***local_118;
  undefined8 uStack_110;
  ulonglong local_108;
  ulonglong local_100;
  undefined8 ***local_f8;
  undefined8 uStack_f0;
  ulonglong local_e8;
  ulonglong uStack_e0;
  LPVOID local_d8;
  undefined8 uStack_d0;
  ulonglong local_c8;
  ulonglong uStack_c0;
  LPVOID local_b8;
  undefined8 uStack_b0;
  undefined8 local_a8;
  ulonglong uStack_a0;
  LPVOID local_98;
  undefined8 uStack_90;
  ulonglong local_88;
  ulonglong uStack_80;
  LPVOID local_78;
  undefined8 uStack_70;
  ulonglong local_68;
  ulonglong uStack_60;
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_368;
  uStack_d0 = 0;
  local_c8 = _DAT_140055c10;
  uStack_c0 = _UNK_140055c18;
  local_d8 = (LPVOID)0x0;
  local_78 = (LPVOID)0x0;
  uStack_70 = 0;
  local_68 = 0;
  uStack_60 = 0;
  local_318 = param_1;
  uVar2 = FUN_14002d22c((undefined1 (*) [32])L".package");
  FUN_140001934(&local_78,(undefined8 *)L".package",uVar2);
  uStack_90 = 0;
  local_88 = _DAT_140055c10;
  uStack_80 = _UNK_140055c18;
  local_98 = (LPVOID)0x0;
  plVar3 = FUN_140003ef0((longlong *)&local_98,param_2);
  plVar4 = FUN_140003ef0(plVar3,(short *)&local_78);
  local_118 = (wchar_t ***)0x0;
  uStack_110 = 0;
  local_108 = 0;
  local_100 = 0;
  plVar3 = plVar4;
  if (7 < (ulonglong)plVar4[3]) {
    plVar3 = (longlong *)*plVar4;
  }
  FUN_140001b00(&local_118,plVar3,plVar4[2]);
  if (7 < uStack_80) {
    pvVar10 = local_98;
    if ((0xfff < uStack_80 * 2 + 2) &&
       (pvVar10 = *(LPVOID *)((longlong)local_98 + -8),
       0x1f < (ulonglong)((longlong)local_98 + (-8 - (longlong)pvVar10)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar10);
  }
  local_88 = _DAT_140055c10;
  uStack_80 = _UNK_140055c18;
  local_98 = (LPVOID)((ulonglong)local_98 & 0xffffffffffff0000);
  if (7 < uStack_60) {
    pvVar10 = local_78;
    if ((0xfff < uStack_60 * 2 + 2) &&
       (pvVar10 = *(LPVOID *)((longlong)local_78 + -8),
       0x1f < (ulonglong)((longlong)local_78 + (-8 - (longlong)pvVar10)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar10);
  }
  local_68 = _DAT_140055c10;
  uStack_60 = _UNK_140055c18;
  local_78 = (LPVOID)((ulonglong)local_78 & 0xffffffffffff0000);
  bVar1 = FUN_14001f300((LPCWSTR)&local_118);
  if (bVar1) {
    piVar5 = (int *)FUN_14001c8bc();
    bVar1 = FUN_14001c930(piVar5,0);
    if (bVar1) {
      FUN_140002e14(local_310,1);
      FUN_1400012f0(local_310,"Read \"");
      ppppwVar11 = &local_118;
      if (7 < local_100) {
        ppppwVar11 = (wchar_t ****)local_118;
      }
      FUN_14000230c(local_310,ppppwVar11,local_108);
      FUN_1400012f0(local_310,"\" package file");
      puVar6 = FUN_14001c8bc();
      FUN_140006fb4((longlong)puVar6,0,
                    (undefined1 (*) [32])
                    L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\PackageFile.cpp",0x2d,
                    (undefined1 (*) [32])L"PackageFile::loadFromAppDir",(longlong)local_310);
      FUN_140003a14((longlong)local_288);
      local_288[0] = std::ios_base::vftable;
      std::ios_base::_Ios_base_dtor((ios_base *)local_288);
    }
    ppppwVar11 = &local_118;
    if (7 < local_100) {
      ppppwVar11 = (wchar_t ****)local_118;
    }
    FUN_1400095b4(local_228,(wchar_t *)ppppwVar11,1,0x40,1);
    *(undefined ***)((longlong)local_228 + (longlong)*(int *)(local_228[0] + 4)) =
         std::basic_ifstream<char,std::char_traits<char>_>::vftable;
    *(int *)((longlong)&iStack_22c + (longlong)*(int *)(local_228[0] + 4)) =
         *(int *)(local_228[0] + 4) + -0xb0;
    if (*(int *)((longlong)aiStack_218 + (longlong)*(int *)(local_228[0] + 4)) != 0) {
      pbVar8 = FUN_140015dcc((basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                             &local_f8);
      plVar3 = FUN_1400034a4(local_310);
      puVar9 = FUN_1400032c0(&local_330,
                             "s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\PackageFile.cpp"
                             ,"PackageFile::loadFromAppDir",0x31);
      plVar3 = FUN_1400015f4(plVar3,"Error opening \"");
      plVar3 = FUN_140003ec4(plVar3,&local_118);
      plVar3 = FUN_1400015f4(plVar3,"\" file: ");
      plVar3 = FUN_140009f54(plVar3,(LPCSTR)pbVar8);
      FUN_140007140(&local_78,(longlong)plVar3,puVar9);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(&local_78,(ThrowInfo *)&DAT_14006f4c0);
    }
    uStack_b0 = 0;
    local_a8 = _DAT_140056300;
    uStack_a0 = _UNK_140056308;
    local_b8 = (LPVOID)0x0;
    pbVar7 = std::getline<char,std::char_traits<char>,std::allocator<char>_>
                       ((basic_istream<char,struct_std::char_traits<char>_> *)local_228,
                        (basic_string<char,std::char_traits<char>,std::allocator<char>,_STL70> *)
                        &local_b8);
    if (((byte)pbVar7[(longlong)*(int *)(*(longlong *)pbVar7 + 4) + 0x10] & 6) == 0) {
      piVar5 = (int *)FUN_14001c8bc();
      bVar1 = FUN_14001c930(piVar5,0);
      if (bVar1) {
        FUN_140002e14(local_310,1);
        FUN_1400012f0(local_310,"Package name is [");
        FUN_140024a4c((LPWSTR)&local_f8,(LPCSTR)&local_b8);
        ppppuVar12 = &local_f8;
        if (7 < uStack_e0) {
          ppppuVar12 = (undefined8 ****)local_f8;
        }
        FUN_14000230c(local_310,ppppuVar12,local_e8);
        FID_conflict__Tidy_deallocate((longlong *)&local_f8);
        FUN_1400012f0(local_310,"]");
        puVar6 = FUN_14001c8bc();
        FUN_140006fb4((longlong)puVar6,0,
                      (undefined1 (*) [32])
                      L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\PackageFile.cpp",
                      0x37,(undefined1 (*) [32])L"PackageFile::loadFromAppDir",(longlong)local_310);
        FUN_140003a14((longlong)local_288);
        local_288[0] = std::ios_base::vftable;
        std::ios_base::_Ios_base_dtor((ios_base *)local_288);
      }
      plVar3 = FUN_140009a14(local_310,(LPCSTR)&local_b8);
      uStack_f0 = 0;
      local_e8 = _DAT_140055c10;
      uStack_e0 = _UNK_140055c18;
      local_f8 = (undefined8 ***)0x0;
      FUN_1400045c0((longlong)(plVar3 + 1),(longlong *)&local_330);
      if (local_330 != (undefined8 *)0x0) {
        FID_conflict_assign((longlong *)&local_f8,local_330,local_328);
      }
      if (7 < uStack_c0) {
        pvVar10 = local_d8;
        if ((0xfff < uStack_c0 * 2 + 2) &&
           (pvVar10 = *(LPVOID *)((longlong)local_d8 + -8),
           0x1f < (ulonglong)((longlong)local_d8 + (-8 - (longlong)pvVar10)))) {
                    /* WARNING: Subroutine does not return */
          FUN_14002d050();
        }
        thunk_FUN_14002d0c8(pvVar10);
      }
      local_c8 = _DAT_140055c10;
      uStack_c0 = _UNK_140055c18;
      local_d8 = (LPVOID)((ulonglong)local_d8 & 0xffffffffffff0000);
      FUN_140027850(&local_d8,&local_f8,0x20);
      local_e8 = _DAT_140055c10;
      uStack_e0 = _UNK_140055c18;
      local_f8 = (undefined8 ***)((ulonglong)local_f8 & 0xffffffffffff0000);
      FUN_140003a14((longlong)local_288);
      local_288[0] = std::ios_base::vftable;
      std::ios_base::_Ios_base_dtor((ios_base *)local_288);
    }
    if (0xf < uStack_a0) {
      pvVar10 = local_b8;
      if ((0xfff < uStack_a0 + 1) &&
         (pvVar10 = *(LPVOID *)((longlong)local_b8 + -8),
         0x1f < (ulonglong)((longlong)local_b8 + (-8 - (longlong)pvVar10)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar10);
    }
    local_a8 = _DAT_140056300;
    uStack_a0 = _UNK_140056308;
    local_b8 = (LPVOID)((ulonglong)local_b8 & 0xffffffffffffff00);
    FUN_140009ba4((longlong)local_178);
    local_178[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_178);
  }
  FUN_14001d038(param_1,&local_d8);
  if (7 < local_100) {
    ppppwVar11 = (wchar_t ****)local_118;
    if ((0xfff < local_100 * 2 + 2) &&
       (ppppwVar11 = (wchar_t ****)local_118[-1],
       0x1f < (ulonglong)((longlong)local_118 + (-8 - (longlong)ppppwVar11)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppwVar11);
  }
  local_108 = 0;
  local_100 = 7;
  local_118 = (wchar_t ***)((ulonglong)local_118 & 0xffffffffffff0000);
  if (7 < uStack_c0) {
    pvVar10 = local_d8;
    if ((0xfff < uStack_c0 * 2 + 2) &&
       (pvVar10 = *(LPVOID *)((longlong)local_d8 + -8),
       0x1f < (ulonglong)((longlong)local_d8 + (-8 - (longlong)pvVar10)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar10);
  }
  return param_1;
}

