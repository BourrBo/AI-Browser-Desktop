// FUN_1400222b4 @ 1400222b4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

bool FUN_1400222b4(longlong param_1,undefined8 ***param_2)

{
  undefined8 ***pppuVar1;
  undefined8 ***pppuVar2;
  undefined8 **ppuVar3;
  bool bVar4;
  byte bVar5;
  bool bVar6;
  undefined8 ***pppuVar7;
  longlong *plVar8;
  int *piVar9;
  ulonglong uVar10;
  undefined *puVar11;
  undefined8 ****ppppuVar12;
  char *pcVar13;
  undefined1 auStackY_178 [32];
  longlong local_140 [17];
  undefined **local_b8 [12];
  undefined8 ***local_58;
  undefined8 uStack_50;
  ulonglong local_48;
  ulonglong uStack_40;
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_178;
  bVar4 = FUN_140006ccc(param_1);
  if (bVar4) {
    bVar4 = false;
  }
  else {
    pppuVar7 = FUN_1400050dc(param_1);
    if (pppuVar7 != param_2) {
      ppuVar3 = *pppuVar7;
      *pppuVar7 = *param_2;
      *param_2 = ppuVar3;
      ppuVar3 = pppuVar7[1];
      pppuVar7[1] = param_2[1];
      param_2[1] = ppuVar3;
    }
    pppuVar1 = param_2 + 2;
    pppuVar2 = pppuVar7 + 2;
    if (pppuVar2 != pppuVar1) {
      ppuVar3 = *pppuVar2;
      *pppuVar2 = *pppuVar1;
      *pppuVar1 = ppuVar3;
      ppuVar3 = pppuVar7[3];
      pppuVar7[3] = param_2[3];
      param_2[3] = ppuVar3;
    }
    bVar4 = true;
    if (pppuVar7 != (undefined8 ***)0x0) {
      FUN_14000436c((longlong *)pppuVar7,1);
    }
    plVar8 = FUN_140010ae0((longlong *)param_2,&PTR_u_Application_140071010);
    FUN_140002234(plVar8,&local_58,&PTR_u_win_norestart_140071090);
    if (*(char *)(local_48 + 0x19) == '\0') {
      bVar5 = FUN_140003f74(&PTR_u_win_norestart_140071090,(undefined8 *)(local_48 + 0x20));
      if ((bVar5 == 0) && (local_48 != *plVar8)) {
        bVar4 = FUN_14000eac4(local_48 + 0x20);
        piVar9 = (int *)FUN_14001c8bc();
        bVar6 = FUN_14001c930(piVar9,0);
        puVar11 = PTR_u_win_norestart_140071090;
        if (bVar6) {
          local_58 = (undefined8 ****)0x0;
          uStack_50 = 0;
          local_48 = 0;
          uStack_40 = 0;
          uVar10 = FUN_14002d22c((undefined1 (*) [32])PTR_u_win_norestart_140071090);
          FUN_140001934(&local_58,(undefined8 *)puVar11,uVar10);
          FUN_140002e14(local_140,1);
          ppppuVar12 = &local_58;
          if (7 < uStack_40) {
            ppppuVar12 = (undefined8 ****)local_58;
          }
          FUN_14000230c(local_140,ppppuVar12,local_48);
          FUN_1400012f0(local_140,"=");
          pcVar13 = "false";
          if (bVar4) {
            pcVar13 = "true";
          }
          FUN_1400012f0(local_140,pcVar13);
          FUN_1400012f0(local_140," from config file");
          puVar11 = FUN_14001c8bc();
          FUN_140006fb4((longlong)puVar11,0,
                        (undefined1 (*) [32])
                        L"s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                        ,0xf7,(undefined1 (*) [32])L"`anonymous-namespace\'::needRestartLauncher",
                        (longlong)local_140);
          FUN_140003a14((longlong)local_b8);
          local_b8[0] = std::ios_base::vftable;
          std::ios_base::_Ios_base_dtor((ios_base *)local_b8);
          if (7 < uStack_40) {
            ppppuVar12 = (undefined8 ****)local_58;
            if ((0xfff < uStack_40 * 2 + 2) &&
               (ppppuVar12 = (undefined8 ****)local_58[-1],
               0x1f < (ulonglong)((longlong)local_58 + (-8 - (longlong)ppppuVar12)))) {
                    /* WARNING: Subroutine does not return */
              FUN_14002d050();
            }
            thunk_FUN_14002d0c8(ppppuVar12);
          }
        }
        bVar4 = !bVar4;
      }
    }
    *(undefined8 ****)(param_1 + 0xf0) = param_2;
  }
  return bVar4;
}

