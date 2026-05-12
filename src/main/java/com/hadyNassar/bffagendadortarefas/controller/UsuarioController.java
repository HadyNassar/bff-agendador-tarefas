package com.hadyNassar.bffagendadortarefas.controller;


import com.hadyNassar.bffagendadortarefas.business.UsuarioService;
import com.hadyNassar.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.hadyNassar.bffagendadortarefas.business.dto.in.LoginRequestDTO;
import com.hadyNassar.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.hadyNassar.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.hadyNassar.bffagendadortarefas.business.dto.out.EnderecoDTOResponse;
import com.hadyNassar.bffagendadortarefas.business.dto.out.TelefoneDTOResponse;
import com.hadyNassar.bffagendadortarefas.business.dto.out.UsuarioDTOResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@Tag(name = "Usuário", description = "Cadastro e login de usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;


    @PostMapping
    @Operation (summary = "Salvar usuarios", description = "Cria um novo usuario")
    @ApiResponse(responseCode = "200", description = "Usuário salvo com sucesso")
    @ApiResponse(responseCode = "400",description = "Usuário já cadastrado")
    @ApiResponse(responseCode = "500",description = "Erro de servidor")
    public ResponseEntity<UsuarioDTOResponse> salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO) {
        return ResponseEntity.ok(usuarioService.salvaUsuario(usuarioDTO));
    }

    @PostMapping("/login")
    @Operation (summary = "Login usuário", description = "Login do usuário")
    @ApiResponse(responseCode = "200", description = "Usuário logado com sucesso")
    @ApiResponse(responseCode = "401",description = "Credenciais inválidas")
    @ApiResponse(responseCode = "500",description = "Erro de servidor")
    public String login(@RequestBody LoginRequestDTO usuarioDTO) {
        return usuarioService.loginUsuario(usuarioDTO);
    }

    @GetMapping
    @Operation (summary = "Buscar dados de usuarios por Email",
            description = "Buscar dados do usuario")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado com sucesso")
    @ApiResponse(responseCode = "404",description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500",description = "Erro de servidor")
    public ResponseEntity<UsuarioDTOResponse> buscaUsuarioPorEmail(@RequestParam("email")
                                                               String email,
                                                                  @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email, token));
    }

    @DeleteMapping("/{email}")
    @Operation (summary = "Deleta usuarios", description = "Deleta usuario por ID")
    @ApiResponse(responseCode = "200", description = "Usuário deletado com sucesso")
    @ApiResponse(responseCode = "404",description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500",description = "Erro de servidor")
    public ResponseEntity<Void> deletaUsuarioPorEmail(@PathVariable String email,
                                                      @RequestHeader("Authorization") String token){
        usuarioService.deletaUsuarioPorEmail(email, token);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    @Operation (summary = "Atualizar dados do usuarios",
            description = "Atualiza dado usuario")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
    @ApiResponse(responseCode = "404",description = "Usuário não cadastrado")
    @ApiResponse(responseCode = "500",description = "Erro de servidor")
    public ResponseEntity<UsuarioDTOResponse> atualizaDadoUsuario(@RequestBody UsuarioDTORequest dto,
                                                                 @RequestHeader("Authorization")
                                                          String token) {
        return ResponseEntity.ok(usuarioService.atualizaDadosUsuario(token, dto));

    }

    @PutMapping("/endereco")
    @Operation (summary = "Atualiza Endereço de Usuários",
            description = "Atualiza endereço do usuário")
    @ApiResponse(responseCode = "200", description = "Endereço atualizado sucesso")
    @ApiResponse(responseCode = "404",description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500",description = "Erro de servidor")
    public ResponseEntity<EnderecoDTOResponse> atualizaEndereco(@RequestBody EnderecoDTORequest dto,
                                                                @RequestParam("id") Long id,
                                                                @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.atualizaEndereco(id, dto, token));
    }

    @PutMapping("/telefone")
    @Operation (summary = "Atualiza Telefone de Usuários",
            description = "Atualiza telefone do usuário")
    @ApiResponse(responseCode = "200", description = "Telefone atualizado sucesso")
    @ApiResponse(responseCode = "404",description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500",description = "Erro de servidor")
    public ResponseEntity<TelefoneDTOResponse> atualizaTelefone(@RequestBody TelefoneDTORequest dto,
                                                                @RequestParam("id") Long id,
                                                                @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.atualizaTelefone(id, dto, token));
    }

    @PostMapping("/endereco")
    @Operation (summary = "Salvar Endereço de usuarios",
            description = "Salva o endereço do  usuario")
    @ApiResponse(responseCode = "200", description = "Enderço salvo com sucesso")
    @ApiResponse(responseCode = "404",description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500",description = "Erro de servidor")
    public ResponseEntity<EnderecoDTOResponse> cadastraEndereco(@RequestBody EnderecoDTORequest dto,
                                                               @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.cadastraEndereco(token, dto));
    }

    @PostMapping("/telefone")
    @Operation (summary = "Salvar Telefone de usuarios",
            description = "Salva o telefone do  usuario")
    @ApiResponse(responseCode = "200", description = "Telefone salvo com sucesso")
    @ApiResponse(responseCode = "404",description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500",description = "Erro de servidor")
    public ResponseEntity<TelefoneDTOResponse> cadastraTelefone(@RequestBody TelefoneDTORequest dto,
                                                               @RequestHeader(name = "Authorization", required = false) String token) {
        return ResponseEntity.ok(usuarioService.cadastraTelefone(token, dto));
    }

}


