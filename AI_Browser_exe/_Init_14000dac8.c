// _Init @ 14000dac8

/* Library Function - Single Match
    protected: void __cdecl std::basic_filebuf<char,struct std::char_traits<char> >::_Init(struct
   _iobuf * __ptr64,enum std::basic_filebuf<char,struct std::char_traits<char> >::_Initfl) __ptr64
   
   Library: Visual Studio 2019 Release */

void __thiscall
std::basic_filebuf<char,std::char_traits<char>_>::_Init
          (basic_filebuf<char,std::char_traits<char>_> *this,_iobuf *param_1,_Initfl param_2)

{
  undefined8 uVar1;
  longlong local_res8;
  longlong local_res10;
  longlong local_res20;
  
  this[0x71] = (basic_filebuf<char,std::char_traits<char>_>)0x0;
  *(basic_filebuf<char,std::char_traits<char>_> **)(this + 0x18) = this + 8;
  *(basic_filebuf<char,std::char_traits<char>_> **)(this + 0x38) = this + 0x28;
  *(basic_filebuf<char,std::char_traits<char>_> **)(this + 0x20) = this + 0x10;
  this[0x7c] = (basic_filebuf<char,std::char_traits<char>_>)(param_2 == 1);
  *(basic_filebuf<char,std::char_traits<char>_> **)(this + 0x50) = this + 0x48;
  *(basic_filebuf<char,std::char_traits<char>_> **)(this + 0x58) = this + 0x4c;
  *(basic_filebuf<char,std::char_traits<char>_> **)(this + 0x40) = this + 0x30;
  *(undefined8 *)(this + 0x10) = 0;
  *(undefined8 *)(this + 0x30) = 0;
  *(undefined4 *)(this + 0x4c) = 0;
  *(undefined8 *)(this + 8) = 0;
  *(undefined8 *)(this + 0x28) = 0;
  *(undefined4 *)(this + 0x48) = 0;
  if (param_1 != (_iobuf *)0x0) {
    local_res8 = 0;
    local_res10 = 0;
    local_res20 = 0;
    _get_stream_buffer_pointers((longlong)param_1,&local_res8,&local_res10,&local_res20);
    *(longlong *)(this + 0x18) = local_res8;
    *(longlong *)(this + 0x20) = local_res8;
    *(longlong *)(this + 0x38) = local_res10;
    *(longlong *)(this + 0x40) = local_res10;
    *(longlong *)(this + 0x50) = local_res20;
    *(longlong *)(this + 0x58) = local_res20;
  }
  *(_iobuf **)(this + 0x80) = param_1;
  uVar1 = DAT_140072cd8;
  *(undefined8 *)(this + 0x68) = 0;
  *(undefined8 *)(this + 0x74) = uVar1;
  return;
}

