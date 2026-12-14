// FUN_1400112b8 @ 1400112b8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

longlong * FUN_1400112b8(longlong *param_1,wchar_t *param_2)

{
  ulonglong uVar1;
  basic_istream<char,std::char_traits<char>_> *pbVar2;
  longlong *plVar3;
  undefined **ppuVar4;
  longlong lVar5;
  short ****ppppsVar6;
  undefined8 *puVar7;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar8;
  LPVOID pvVar9;
  wchar_t *pwVar10;
  short ****ppppsVar11;
  short *psVar12;
  ulonglong uVar13;
  longlong lVar14;
  ulonglong uVar15;
  uint uVar16;
  bool bVar18;
  undefined1 auStackY_458 [32];
  undefined *local_420;
  LPVOID local_418;
  undefined8 uStack_410;
  undefined **local_408;
  LPVOID *local_400;
  undefined **local_3f8;
  LPVOID *local_3f0;
  longlong *local_3e8;
  longlong *local_3e0;
  longlong local_3d8 [2];
  byte abStack_3c8 [160];
  undefined **local_328 [12];
  longlong local_2c8 [17];
  undefined **local_240 [12];
  longlong local_1e0 [29];
  short ***local_f8;
  undefined8 uStack_f0;
  ulonglong local_e8;
  ulonglong local_e0;
  undefined8 *local_d8;
  ulonglong uStack_d0;
  undefined8 local_c8;
  ulonglong local_c0;
  LPVOID local_b8;
  undefined8 uStack_b0;
  undefined8 local_a8;
  ulonglong local_a0;
  LPVOID local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  ulonglong uStack_80;
  undefined8 local_78 [8];
  ulonglong local_38;
  ulonglong uVar17;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_458;
  pwVar10 = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    pwVar10 = *(wchar_t **)param_2;
  }
  local_3e0 = param_1;
  FUN_1400095b4(local_3d8,pwVar10,1,0x40,1);
  if (*(int *)(abStack_3c8 + *(int *)(local_3d8[0] + 4)) != 0) {
    pbVar8 = FUN_140015dcc((basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                           &local_b8);
    plVar3 = FUN_1400034a4(local_2c8);
    puVar7 = FUN_1400032c0(&local_d8,
                           "s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\CfgFile.cpp",
                           "CfgFile::load",0x9d);
    plVar3 = FUN_1400015f4(plVar3,"Error opening \"");
    plVar3 = FUN_140003ec4(plVar3,(undefined8 *)param_2);
    plVar3 = FUN_1400015f4(plVar3,"\" file: ");
    plVar3 = FUN_140009f54(plVar3,(LPCSTR)pbVar8);
    FUN_140007140(local_78,(longlong)plVar3,puVar7);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_78,(ThrowInfo *)&DAT_14006f4c0);
  }
  FUN_140003238(param_1);
  local_420 = PTR_DAT_140071098;
  local_418 = (LPVOID)0x0;
  uStack_410 = 0;
  local_418 = (LPVOID)FUN_140026798(0x40);
  *(LPVOID *)local_418 = local_418;
  *(LPVOID *)((longlong)local_418 + 8) = local_418;
  *(LPVOID *)((longlong)local_418 + 0x10) = local_418;
  *(undefined2 *)((longlong)local_418 + 0x18) = 0x101;
  local_3f8 = &local_420;
  local_3f0 = &local_418;
  local_408 = &local_420;
  local_400 = &local_418;
  uStack_90 = 0;
  local_88 = _DAT_140056300;
  uStack_80 = _UNK_140056308;
  local_98 = (LPVOID)0x0;
  local_3e8 = param_1;
  pbVar2 = std::getline<char,std::char_traits<char>,std::allocator<char>_>
                     ((basic_istream<char,struct_std::char_traits<char>_> *)local_3d8,
                      (basic_string<char,std::char_traits<char>,std::allocator<char>,_STL70> *)
                      &local_98);
  uVar17 = 0;
LAB_1400113e2:
  if (((byte)pbVar2[(longlong)*(int *)(*(longlong *)pbVar2 + 4) + 0x10] & 6) != 0) {
    if ((abStack_3c8[*(int *)(local_3d8[0] + 4)] & 1) == 0) {
      pbVar8 = FUN_140015dcc((basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                             &local_b8);
      plVar3 = FUN_1400034a4(local_1e0);
      puVar7 = FUN_1400032c0(&local_d8,
                             "s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\CfgFile.cpp",
                             "CfgFile::load",0xdc);
      plVar3 = FUN_1400015f4(plVar3,"Failed to read \"");
      plVar3 = FUN_140003ec4(plVar3,(undefined8 *)param_2);
      plVar3 = FUN_1400015f4(plVar3,"\" file up to the end: ");
      plVar3 = FUN_140009f54(plVar3,(LPCSTR)pbVar8);
      FUN_140007140(local_78,(longlong)plVar3,puVar7);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_78,(ThrowInfo *)&DAT_14006f4c0);
    }
    FUN_14000a2cc(&local_3f8);
    if (0xf < uStack_80) {
      pvVar9 = local_98;
      if ((0xfff < uStack_80 + 1) &&
         (pvVar9 = *(LPVOID *)((longlong)local_98 + -8),
         0x1f < (ulonglong)((longlong)local_98 + (-8 - (longlong)pvVar9)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar9);
    }
    local_88 = _DAT_140056300;
    uStack_80 = _UNK_140056308;
    local_98 = (LPVOID)((ulonglong)local_98 & 0xffffffffffffff00);
    FUN_1400020b8(&local_418,&local_418,*(longlong **)((longlong)local_418 + 8));
    thunk_FUN_14002d0c8(local_418);
    FUN_140009ba4((longlong)local_328);
    local_328[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_328);
    return param_1;
  }
  uVar16 = (int)uVar17 + 1;
  uVar17 = (ulonglong)uVar16;
  plVar3 = FUN_140009a14(local_2c8,(LPCSTR)&local_98);
  uStack_f0 = 0;
  local_e8 = 0;
  local_e0 = 7;
  local_f8 = (short ***)0x0;
  FUN_1400045c0((longlong)(plVar3 + 1),(longlong *)&local_d8);
  if (local_d8 != (undefined8 *)0x0) {
    FID_conflict_assign((longlong *)&local_f8,local_d8,uStack_d0);
  }
  FUN_140003a14((longlong)local_240);
  local_240[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_240);
  if (local_e8 != 0) {
    bVar18 = 7 < local_e0;
    ppppsVar6 = &local_f8;
    if (bVar18) {
      ppppsVar6 = (short ****)local_f8;
    }
    if (*(short *)ppppsVar6 == 0x3b) goto LAB_140011901;
    ppppsVar6 = &local_f8;
    if (bVar18) {
      ppppsVar6 = (short ****)local_f8;
    }
    uVar13 = 0;
    if (*(short *)ppppsVar6 != 0x5b) {
      do {
        ppppsVar6 = &local_f8;
        if (bVar18) {
          ppppsVar6 = (short ****)local_f8;
        }
        if (uVar13 < local_e8) {
          psVar12 = (short *)((longlong)ppppsVar6 + uVar13 * 2);
          for (lVar5 = local_e8 - uVar13; lVar5 != 0; lVar5 = lVar5 + -1) {
            if (*psVar12 == 0x3d) {
              if (psVar12 != (short *)0x0) {
                uVar13 = (longlong)psVar12 - (longlong)ppppsVar6 >> 1;
                goto LAB_1400116cb;
              }
              break;
            }
            psVar12 = psVar12 + 1;
          }
        }
        uVar13 = 0xffffffffffffffff;
LAB_1400116cb:
        if (uVar13 == 0xffffffffffffffff) {
          uStack_b0 = 0;
          local_a8 = 0;
          local_a0 = 7;
          local_b8 = (LPVOID)0x0;
          FUN_14000a224(&local_408,&local_f8,&local_b8);
          if (local_a0 < 8) goto LAB_140011633;
          pvVar9 = local_b8;
          if ((0xfff < local_a0 * 2 + 2) &&
             (pvVar9 = *(LPVOID *)((longlong)local_b8 + -8),
             0x1f < (ulonglong)((longlong)local_b8 + (-8 - (longlong)pvVar9)))) {
                    /* WARNING: Subroutine does not return */
            FUN_14002d050();
          }
          goto LAB_1400118f7;
        }
        if (uVar13 == 0) goto LAB_140011702;
        ppppsVar6 = &local_f8;
        if (bVar18) {
          ppppsVar6 = (short ****)local_f8;
        }
        if (*(short *)((longlong)ppppsVar6 + (uVar13 - 1) * 2) != 0x5c) goto LAB_140011702;
        uVar13 = uVar13 + 1;
      } while( true );
    }
    ppppsVar6 = &local_f8;
    if (bVar18) {
      ppppsVar6 = (short ****)local_f8;
    }
    lVar14 = -1;
    lVar5 = -1;
    if (local_e8 - 1 != -1) {
      lVar5 = local_e8 - 1;
    }
    for (ppppsVar11 = (short ****)((longlong)ppppsVar6 + lVar5 * 2); *(short *)ppppsVar11 != 0x5d;
        ppppsVar11 = (short ****)((longlong)ppppsVar11 + -2)) {
      if (ppppsVar11 == ppppsVar6) goto LAB_14001152e;
    }
    lVar14 = (longlong)ppppsVar11 - (longlong)ppppsVar6 >> 1;
LAB_14001152e:
    if (lVar14 == -1) {
      plVar3 = FUN_1400034a4(local_1e0);
      puVar7 = FUN_1400032c0(&local_d8,
                             "s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\CfgFile.cpp",
                             "CfgFile::load",0xb8);
      plVar3 = FUN_1400015f4(plVar3,"Error parsing [");
      plVar3 = FUN_140003ec4(plVar3,(undefined8 *)param_2);
      plVar3 = FUN_1400015f4(plVar3,"] file at ");
      plVar3 = FUN_140007cac(plVar3,uVar16);
      plVar3 = FUN_1400015f4(plVar3,": Missing \']\' character");
      FUN_140007140(local_78,(longlong)plVar3,puVar7);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_78,(ThrowInfo *)&DAT_14006f4c0);
    }
    FUN_14000a2cc(&local_3f8);
    local_d8 = (undefined8 *)0x0;
    uStack_d0 = 0;
    local_c8 = 0;
    local_c0 = 0;
    if (local_e8 == 0) {
                    /* WARNING: Subroutine does not return */
      FUN_14000ea34();
    }
    uVar13 = lVar14 - 1U;
    if (local_e8 - 1 < lVar14 - 1U) {
      uVar13 = local_e8 - 1;
    }
    ppppsVar6 = &local_f8;
    if (7 < local_e0) {
      ppppsVar6 = (short ****)local_f8;
    }
    FUN_140001934(&local_d8,(undefined8 *)((longlong)ppppsVar6 + 2),uVar13);
    ppuVar4 = FUN_140010ee8(&local_d8);
    if (7 < local_c0) {
      puVar7 = local_d8;
      if ((0xfff < local_c0 * 2 + 2) &&
         (puVar7 = (undefined8 *)local_d8[-1],
         0x1f < (ulonglong)((longlong)local_d8 + (-8 - (longlong)puVar7)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(puVar7);
    }
    local_c8 = 0;
    local_c0 = 7;
    local_d8 = (undefined8 *)((ulonglong)local_d8 & 0xffffffffffff0000);
    local_420 = PTR_DAT_140071098;
    if (ppuVar4 != (undefined **)0x0) {
      local_420 = *ppuVar4;
    }
    goto LAB_140011633;
  }
LAB_140011901:
  if (7 < local_e0) {
    ppppsVar6 = (short ****)local_f8;
    if ((0xfff < local_e0 * 2 + 2) &&
       (ppppsVar6 = (short ****)local_f8[-1],
       0x1f < (ulonglong)((longlong)local_f8 + (-8 - (longlong)ppppsVar6)))) goto LAB_140011b86;
    thunk_FUN_14002d0c8(ppppsVar6);
  }
  goto LAB_140011680;
LAB_140011702:
  uVar1 = uVar13 + 1;
  local_b8 = (LPVOID)0x0;
  uStack_b0 = 0;
  local_a8 = 0;
  local_a0 = 0;
  if (local_e8 < uVar1) {
                    /* WARNING: Subroutine does not return */
    FUN_14000ea34();
  }
  uVar15 = 0xffffffffffffffff;
  if (local_e8 - uVar1 != 0xffffffffffffffff) {
    uVar15 = local_e8 - uVar1;
  }
  ppppsVar6 = &local_f8;
  if (bVar18) {
    ppppsVar6 = (short ****)local_f8;
  }
  FUN_140001934(&local_b8,(undefined8 *)((longlong)ppppsVar6 + uVar1 * 2),uVar15);
  local_d8 = (undefined8 *)0x0;
  uStack_d0 = 0;
  local_c8 = 0;
  local_c0 = 0;
  if (local_e8 < uVar13) {
    uVar13 = local_e8;
  }
  ppppsVar6 = &local_f8;
  if (7 < local_e0) {
    ppppsVar6 = (short ****)local_f8;
  }
  FUN_140001934(&local_d8,ppppsVar6,uVar13);
  FUN_14000a224(&local_408,&local_d8,&local_b8);
  if (7 < local_c0) {
    puVar7 = local_d8;
    if ((0xfff < local_c0 * 2 + 2) &&
       (puVar7 = (undefined8 *)local_d8[-1],
       0x1f < (ulonglong)((longlong)local_d8 + (-8 - (longlong)puVar7)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(puVar7);
  }
  local_c8 = 0;
  local_c0 = 7;
  local_d8 = (undefined8 *)((ulonglong)local_d8 & 0xffffffffffff0000);
  if (7 < local_a0) {
    pvVar9 = local_b8;
    if ((0xfff < local_a0 * 2 + 2) &&
       (pvVar9 = *(LPVOID *)((longlong)local_b8 + -8),
       0x1f < (ulonglong)((longlong)local_b8 + (-8 - (longlong)pvVar9)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
LAB_1400118f7:
    thunk_FUN_14002d0c8(pvVar9);
  }
LAB_140011633:
  if (7 < local_e0) {
    ppppsVar6 = (short ****)local_f8;
    if ((0xfff < local_e0 * 2 + 2) &&
       (ppppsVar6 = (short ****)local_f8[-1],
       0x1f < (ulonglong)((longlong)local_f8 + (-8 - (longlong)ppppsVar6)))) {
LAB_140011b86:
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppsVar6);
  }
LAB_140011680:
  pbVar2 = std::getline<char,std::char_traits<char>,std::allocator<char>_>
                     ((basic_istream<char,struct_std::char_traits<char>_> *)local_3d8,
                      (basic_string<char,std::char_traits<char>,std::allocator<char>,_STL70> *)
                      &local_98);
  goto LAB_1400113e2;
}

